package com.wikipedia;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

/**
 * Класс для открытия URL в браузере пользователя. Использует класс Desktop для открытия веб-страниц.
 */
public class BrowserOpener {
    
    /**
     * Открывает указанный URL в браузере пользователя.
     */
    public void openInBrowser(String url) throws IOException {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("URL не может быть пустым");
        }
        
        if (!Desktop.isDesktopSupported()) {
            throw new UnsupportedOperationException(
                "Операция открытия браузера не поддерживается на данной платформе"
            );
        }
        
        Desktop desktop = Desktop.getDesktop();
        if (!desktop.isSupported(Desktop.Action.BROWSE)) {
            throw new UnsupportedOperationException(
                "Действие BROWSE не поддерживается на данной платформе"
            );
        }
        
        try {
            URI uri = new URI(url);
            desktop.browse(uri);
        } catch (URISyntaxException e) {
            throw new IOException("Некорректный URL: " + url, e);
        }
    }
}
