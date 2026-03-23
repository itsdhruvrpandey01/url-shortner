package com.url.shortner.shortening.service.impl;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.url.shortner.shortening.dto.request.TinyUrlRequest;
import com.url.shortner.shortening.dto.response.TinyUrlResponse;
import com.url.shortner.shortening.exception.UrlNotFoundException;
import com.url.shortner.shortening.model.URLMapping;
import com.url.shortner.shortening.repository.URlMappingRepository;
import com.url.shortner.shortening.service.TinyUrlService;
import com.url.shortner.shortening.util.Base62Converter;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TinyUrlServiceImpl implements TinyUrlService{
	private final URlMappingRepository mappingRepository;
	private final Base62Converter base62Converter;

	@Override
	@Transactional
	public TinyUrlResponse createTinyUrl(TinyUrlRequest tinyUrlRequest) {
		try {
			URLMapping urlMapping = new URLMapping();
			urlMapping.setLongUrl(tinyUrlRequest.getLongUrl());
			urlMapping = this.mappingRepository.save(urlMapping);
			String tinyUrl = base62Converter.createBase62(urlMapping.getId());
			urlMapping.setTinyUrl(tinyUrl);
			urlMapping = mappingRepository.save(urlMapping);
			TinyUrlResponse tinyUrlResponse = new TinyUrlResponse();
			tinyUrlResponse.setTinyUrl("localhost:8080/api/tinyUrl/"+urlMapping.getTinyUrl());
			return tinyUrlResponse;
		}catch (DataIntegrityViolationException e) {
			return null;
		}
	}

	@Override
	public String getLongUrlFromTinyUrl(String tinyUrl) {
		URLMapping urlMapping = mappingRepository.findByTinyUrl(tinyUrl).orElseThrow(()->new UrlNotFoundException("URl not found"));
		return urlMapping.getLongUrl();
	}

}
