package com.urlshorter.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

//OLUŞTURULAN KISA LİNK SONUCUNDA KULLANICIYA CEVAP OLARAK GÖNDERİLECEK OLAN YAPI
@Getter
@Setter
@Builder
public class ShortenResponse {

	 private String shortUrl;
	 private String originalUrl;
}
