package com.urlshorter.Service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.urlshorter.DTO.ShortenRequest;
import com.urlshorter.DTO.ShortenResponse;
import com.urlshorter.Entity.urlEntity;
import com.urlshorter.Repository.UrlRepo;
import com.urlshorter.Service.IService.IUrlService;

@Service
public class UrlService implements IUrlService{
	
	@Autowired
	private UrlRepo urlRepo;
	// veritabanı ile konuşacak olan sınıftan bean alma
	
	private static final String caracthers ="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"; 
    private static final int lengthShortcode = 6;

    
    //Kullanıcıya dönecek olan veriler
	@Override
	public ShortenResponse shortenUrl(ShortenRequest request) {
		//önce gelen url null mu değil mi, sadece boşluktan mu oluşuyor
		if(request.getUrl()==null || request.getUrl().isBlank()) {
			throw new RuntimeException("Boş url göndermezsin");
		}
		//kısa kod üretme zamanı
        String shortCode = generateShortCode();

        // Entity oluştur
        urlEntity url = urlEntity.builder()
                .originalUrl(request.getUrl())
                .shortCode(shortCode)
                .clickCount(0L)
                .createdAt(LocalDateTime.now())
                .build();

        // DBkaydet
        urlRepo.save(url);

        // Response dön, dönecek olan kısa url de mutlaka sunucun ana kökü dikkate alınmalı en azından ıp ksımı için
        return ShortenResponse.builder()
                .shortUrl("http://urlshorterer.up.railway.app/" + shortCode)
                .originalUrl(request.getUrl())
                .build();
		
		
	}

	@Override
	public String getOriginalUrl(String shortCode) {
		//db den orijinal url yi arıyor bunuda short code sayesinde arıyor
		//bulursa url alanını doludurur bulamazsa hata döndürecek
		urlEntity url = urlRepo.findByShortCode(shortCode)
	                .orElseThrow(() -> new RuntimeException("URL bulunamadı"));

	        // click count artır
			// kullanıcı kısa url ye bastıktan sonra bu kısım çalışır basmadan çalışmaz
		//ondan dolayı tıklanma sayısı arttırılır burada
	        url.setClickCount(url.getClickCount() + 1);
	       //değişklikleşr kaydet
	        // üstteki db den gelen veride ıd değeri var, ıd değeri varsa eski sütun üstünde update yaparken
	        //ıd değeri yoksa insert yapar
	        url.setExpirationDate(LocalDateTime.now());
	        
	        urlRepo.save(url);
	        //original url döndür
	        return url.getOriginalUrl();
	}
	
	
	
	private String generateShortCode() {

        Random random = new Random();
        //StringBuilder yapma sebebi daha kolay değiştirebilme özelliği
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < lengthShortcode; i++) {
            int index = random.nextInt(caracthers.length());
            sb.append(caracthers.charAt(index));
        }

        return sb.toString();
    }

}
