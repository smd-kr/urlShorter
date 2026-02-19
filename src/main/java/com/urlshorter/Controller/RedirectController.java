package com.urlshorter.Controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.urlshorter.Service.UrlService;
@RestController
public class RedirectController {
    
    @Autowired
    private UrlService urlService;
    
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        
        // ÖNEMLİ: Eğer shortCode "shorten" veya "index" ise yönlendirme yapma!
        // Çünkü bu kelimeler senin diğer endpoint'lerin.
        if (shortCode.equals("shorten") || shortCode.equals("static")) {
             return null; 
        }

        String originalUrl = urlService.getOriginalUrl(shortCode);
        //kısaştılan linki ile sunucuya gelinir sunucuya gelir,
        //uzun link db den çekilpi kullanıcıya döndürülür
       
        // db deki linkte http protokolü varsa sorun yok eklemeden devam et
        //ama eğer yoksa eklemen lazım.
        if (originalUrl != null) {
            if (!originalUrl.startsWith("http")) {
                originalUrl = "http://" + originalUrl;
            }
            return ResponseEntity
                    .status(302)
                    .location(URI.create(originalUrl))
                    .build();
        }
        
        return ResponseEntity.notFound().build(); //404 hatası
    }
}