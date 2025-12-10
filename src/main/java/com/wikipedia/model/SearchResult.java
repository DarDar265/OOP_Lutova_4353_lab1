package com.wikipedia.model;

import com.google.gson.annotations.SerializedName;

/**
 * Класс для представления одного результата поиска в Википедии. Содержит информацию об отдельной статье.
 */
public class SearchResult {
    
    @SerializedName("pageid")
    private int pageId;
    
    @SerializedName("title")
    private String title;
    
    @SerializedName("snippet")
    private String snippet;
    
    /**
     * Получает идентификатор страницы.
     */
    public int getPageId() {
        return pageId;
    }
    
    /**
     * Устанавливает идентификатор страницы.
     */
    public void setPageId(int pageId) {
        this.pageId = pageId;
    }
    
    /**
     * Получает заголовок статьи.
     */
    public String getTitle() {
        return title;
    }
    
    /**
     * Устанавливает заголовок статьи.
     */
    public void setTitle(String title) {
        this.title = title;
    }
    
    /**
     * Получает фрагмент текста статьи.
     */
    public String getSnippet() {
        return snippet;
    }
    
    /**
     * Устанавливает фрагмент текста статьи.
     */
    public void setSnippet(String snippet) {
        this.snippet = snippet;
    }
    
    /**
     * Получает URL статьи на основе pageid.
     */
    public String getUrl() {
        return "https://ru.wikipedia.org/w/index.php?curid=" + pageId;
    }
    
    /**
     * Возвращает строковое представление результата поиска.
     */
    @Override
    public String toString() {
        return String.format("%s\n%s", title, snippet);
    }
}
