package com.wikipedia.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Класс для представления ответа от API Википедии при поиске.
 */
public class WikipediaSearchResponse {
    
    @SerializedName("query")
    private Query query;
    
    /**
     * Получает объект Query из ответа.
     */
    public Query getQuery() {
        return query;
    }
    
    /**
     * Устанавливает объект Query.
     */
    public void setQuery(Query query) {
        this.query = query;
    }
    
    /**
     * Внутренний класс для представления секции query в JSON ответе.
     */
    public static class Query {
        
        @SerializedName("search")
        private List<SearchResult> search;
        
        /**
         * Получает список результатов поиска.
         */
        public List<SearchResult> getSearch() {
            return search;
        }
        
        /**
         * Устанавливает список результатов поиска.
         */
        public void setSearch(List<SearchResult> search) {
            this.search = search;
        }
    }
}
