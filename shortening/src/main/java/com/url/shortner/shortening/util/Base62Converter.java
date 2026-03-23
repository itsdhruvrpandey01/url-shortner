package com.url.shortner.shortening.util;

import org.springframework.stereotype.Component;

import lombok.NoArgsConstructor;

@NoArgsConstructor
@Component
// now why base62 not base base64 
// so base62 encoding has 62 characters [0-9][A-Z][a-z] all are URL safe
//while base64 have additional characters like +,/,= and all are not URL safe
public class Base62Converter {
	private static final String BASE62 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final long BASE = 62;
	public String createBase62(Long urlID) {
		StringBuilder tinyUrl = new StringBuilder();
		if(urlID==0) {
			return String.valueOf(BASE62.charAt(0));
		}
		while(urlID>0) {
			long remainder = urlID%BASE;
			tinyUrl.append(BASE62.charAt((int)remainder));
			urlID/=BASE;
		}
		return tinyUrl.reverse().toString();
	}
}

//ldap
//ad
//ad vs ldap