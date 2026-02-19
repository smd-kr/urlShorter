package com.urlshorter.Service.IService;

import com.urlshorter.DTO.ShortenRequest;
import com.urlshorter.DTO.ShortenResponse;

public interface IUrlService {

	//Url kısaltma işlemi
	ShortenResponse shortenUrl(ShortenRequest request);
	
	// Geri dönüş için orjinal url bulma Redirect
	String getOriginalUrl(String shortCode);
	
}
