package com.urlshorter.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; // ÖNEMLİ: Sayfa döndürmek için bu şart
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.urlshorter.DTO.ShortenRequest;
import com.urlshorter.DTO.ShortenResponse;
import com.urlshorter.Service.UrlService;

@Controller
public class UrlController {

    @Autowired
    private UrlService urlService;

    //klasik index sınıfı
    @GetMapping("/")
    public String index() {
        return "index"; 
    }

    //html ksımından bu metod bu şekilde gelecek
    @PostMapping("/shorten")
    public String shorten(@RequestParam(required = false) String url, Model model) {
       //Model kullanıcıya gidecek olan url ekranda görünecek
    	if (url == null || url.trim().isEmpty()) {
            return "redirect:/"; 
        }

        ShortenRequest request = new ShortenRequest();
        request.setUrl(url);

        // index return edilirken yanında model deki veriler de gönderilir
        //spring bunu otomatikmen yapar 
        
        ShortenResponse response = urlService.shortenUrl(request);
        model.addAttribute("shortUrl", response.getShortUrl());
        return "index"; // Sonucu index.html üzerinde gösterir
    }

//manuel olarak yazıllmaya çalışılırdsa 
    @GetMapping("/shorten")
    public String shortenGet() {
        return "redirect:/";
        //redirect gömülü anhatar kelime olark düşünülebilir / sayfasına yönlendiri
    }
}