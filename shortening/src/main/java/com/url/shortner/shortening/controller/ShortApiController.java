package com.url.shortner.shortening.controller;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.url.shortner.shortening.dto.request.TinyUrlRequest;
import com.url.shortner.shortening.dto.response.TinyUrlResponse;
import com.url.shortner.shortening.service.TinyUrlService;

import lombok.RequiredArgsConstructor;



@RequestMapping("/api")
@RestController
@RequiredArgsConstructor
public class ShortApiController {
	
	private final TinyUrlService tinyUrlService;
	@PostMapping("/tinyUrl")
	public ResponseEntity<TinyUrlResponse> createTinyURL(@RequestBody TinyUrlRequest tinyUrlRequest) {
		return ResponseEntity.status(HttpStatus.CREATED).body(tinyUrlService.createTinyUrl(tinyUrlRequest));
	}
	
	@GetMapping("/tinyUrl/{tinyUrl}")
	public ResponseEntity<String> redirectToUrl(@PathVariable String tinyUrl) {
		String longUrl = this.tinyUrlService.getLongUrlFromTinyUrl(tinyUrl);
		return ResponseEntity
		        .status(HttpStatus.FOUND)
		        .location(URI.create(longUrl))
		        .build();
	}
	
	
}
