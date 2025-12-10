package com.wikipedia;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.wikipedia.model.SearchResult;
import com.wikipedia.model.WikipediaSearchResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Класс для работы с API Википедии.
 */
public class WikipediaSearchClient {
    
    private static final String WIKIPEDIA_API_URL = 
        "https://ru.wikipedia.org/w/api.php?action=query&list=search&utf8=&format=json&srsearch=";
    
    private final Gson gson;
    
    /**
     * Конструктор класса WikipediaSearchClient. Инициализирует объект Gson для парсинга JSON.
     */
    public WikipediaSearchClient() {
        this.gson = new Gson();
    }
    
    /**
     * Выполняет поиск статей в Википедии по заданному запросу.
     */
    public List<SearchResult> search(String searchQuery) throws IOException {
        if (searchQuery == null || searchQuery.trim().isEmpty()) {
            throw new IllegalArgumentException("Поисковый запрос не может быть пустым");
        }
        
        String encodedQuery = URLEncoder.encode(searchQuery.trim(), StandardCharsets.UTF_8);
        String apiUrl = WIKIPEDIA_API_URL + encodedQuery;
        
        URL url;
        try {
            URI uri = new URI(apiUrl);
            url = uri.toURL();
        } catch (URISyntaxException e) {
            throw new IOException("Ошибка при создании URL для запроса: " + e.getMessage(), e);
        }
        
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("User-Agent", 
            "WikipediaSearchApp/1.0 (Java; Educational Project; contact: student@example.com)");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
        
        try {
            int responseCode = connection.getResponseCode();
            if (responseCode != HttpURLConnection.HTTP_OK) {
                throw new IOException("Ошибка при подключении к API Википедии. Код ответа: " + responseCode);
            }
            
            StringBuilder response = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }
            
            WikipediaSearchResponse searchResponse = gson.fromJson(
                response.toString(), 
                WikipediaSearchResponse.class
            );
            
            if (searchResponse == null || 
                searchResponse.getQuery() == null || 
                searchResponse.getQuery().getSearch() == null) {
                return new ArrayList<>();
            }
            
            return searchResponse.getQuery().getSearch();
            
        } catch (JsonSyntaxException e) {
            throw new IOException("Ошибка при парсинге JSON ответа: " + e.getMessage(), e);
        } finally {
            connection.disconnect();
        }
    }
}
