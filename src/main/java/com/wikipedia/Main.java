package com.wikipedia;

import com.wikipedia.model.SearchResult;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    
    private static final String EXIT_COMMAND = "exit";
    private static final String QUIT_COMMAND = "quit";
    
    private final WikipediaSearchClient searchClient;
    private final BrowserOpener browserOpener;
    private final Scanner scanner;
    
    /**
     * Конструктор главного класса.
     * Инициализирует необходимые компоненты приложения.
     */
    public Main() {
        this.searchClient = new WikipediaSearchClient();
        this.browserOpener = new BrowserOpener();
        this.scanner = new Scanner(System.in, "UTF-8");
    }
    
    /**
     * Точка входа в приложение.
     */
    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }
    
    /**
     * Основной цикл работы приложения. Обрабатывает пользовательский ввод и выполняет поиск.
     */
    public void run() {
        printWelcomeMessage();
        
        while (true) {
            System.out.print("\nВведите поисковый запрос (или 'exit'/'quit' для выхода): ");
            String userInput = scanner.nextLine().trim();
            
            if (isExitCommand(userInput)) {
                System.out.println("До свидания!");
                break;
            }
            
            if (userInput.isEmpty()) {
                System.out.println("Поисковый запрос не может быть пустым. Попробуйте снова.");
                continue;
            }
            
            try {
                performSearch(userInput);
            } catch (IOException e) {
                System.err.println("Ошибка при выполнении поиска: " + e.getMessage());
                System.err.println("Проверьте подключение к интернету и попробуйте снова.");
            } catch (Exception e) {
                System.err.println("Произошла неожиданная ошибка: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
    
    /**
     * Выполняет поиск и обрабатывает результаты.
     */
    private void performSearch(String query) throws IOException {
        System.out.println("\nВыполняется поиск: " + query);
        System.out.println("Пожалуйста, подождите...\n");
        
        List<SearchResult> results = searchClient.search(query);
        
        if (results.isEmpty()) {
            System.out.println("По вашему запросу ничего не найдено.");
            return;
        }
        
        displaySearchResults(results);
        handleArticleSelection(results);
    }
    
    /**
     * Выводит результаты поиска на экран.
     */
    private void displaySearchResults(List<SearchResult> results) {
        System.out.println("Найдено результатов: " + results.size());
        System.out.println("=" .repeat(80));
        
        for (int i = 0; i < results.size(); i++) {
            SearchResult result = results.get(i);
            System.out.println("\n[" + (i + 1) + "] " + result.getTitle());
            System.out.println(cleanHtmlTags(result.getSnippet()));
            System.out.println("-".repeat(80));
        }
    }
    
    /**
     * Обрабатывает выбор статьи пользователем.
     */
    private void handleArticleSelection(List<SearchResult> results) {
        while (true) {
            System.out.print("\nВведите номер статьи для открытия (1-" + results.size() + 
                           ") или '0' для нового поиска: ");
            
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Пожалуйста, введите номер статьи.");
                continue;
            }
            
            if (isExitCommand(input)) {
                return;
            }
            
            try {
                int choice = Integer.parseInt(input);
                
                if (choice == 0) {
                    return;
                }
                
                if (choice < 1 || choice > results.size()) {
                    System.out.println("Неверный номер. Пожалуйста, введите число от 1 до " + 
                                     results.size() + " или 0 для нового поиска.");
                    continue;
                }
                
                SearchResult selectedResult = results.get(choice - 1);
                openArticle(selectedResult);
                return;
                
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите корректное число.");
            } catch (IOException e) {
                System.err.println("Ошибка при открытии статьи: " + e.getMessage());
                System.err.println("Попробуйте открыть статью вручную по ссылке: " + 
                                 results.get(Integer.parseInt(input) - 1).getUrl());
            }
        }
    }
    
    /**
     * Открывает выбранную статью в браузере.
     */
    private void openArticle(SearchResult result) throws IOException {
        String url = result.getUrl();
        System.out.println("\nОткрывается статья: " + result.getTitle());
        System.out.println("URL: " + url);
        
        try {
            browserOpener.openInBrowser(url);
            System.out.println("Статья открыта в браузере.");
        } catch (UnsupportedOperationException e) {
            System.err.println("Не удалось открыть браузер автоматически.");
            System.err.println("Пожалуйста, откройте статью вручную по ссылке: " + url);
        }
    }
    
    /**
     * Удаляет HTML теги из текста.
     */
    private String cleanHtmlTags(String text) {
        if (text == null) {
            return "";
        }
        return text.replaceAll("<[^>]+>", "").trim();
    }
    
    /**
     * Проверяет, является ли команда командой выхода.
     */
    private boolean isExitCommand(String command) {
        String lowerCommand = command.toLowerCase();
        return lowerCommand.equals(EXIT_COMMAND) || lowerCommand.equals(QUIT_COMMAND);
    }
    
    /**
     * Выводит приветственное сообщение.
     */
    private void printWelcomeMessage() {
        System.out.println("=" .repeat(80));
        System.out.println("          Программа для поиска в Википедии");
        System.out.println("=" .repeat(80));
        System.out.println("Введите поисковый запрос для поиска статей в Википедии.");
        System.out.println("Для выхода введите 'exit' или 'quit'.");
    }
}

