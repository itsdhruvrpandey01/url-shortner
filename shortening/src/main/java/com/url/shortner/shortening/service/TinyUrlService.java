package com.url.shortner.shortening.service;

import com.url.shortner.shortening.dto.request.TinyUrlRequest;
import com.url.shortner.shortening.dto.response.TinyUrlResponse;

public interface TinyUrlService {
	TinyUrlResponse createTinyUrl(TinyUrlRequest tinyUrl);
	String getLongUrlFromTinyUrl(String tinyUrl);
}
