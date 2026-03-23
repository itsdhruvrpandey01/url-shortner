package com.url.shortner.shortening.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "url_mapping")
@Data
@NoArgsConstructor
@AllArgsConstructor
// table to store the destination urls and tiny url of the same 
public class URLMapping {
	// id is used for creating the alias(tinyUrl) for the destinationUrl(longUrl) 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Long id;
	
	// base62 value of ID
	@Column(name ="tiny_url",unique = true)
	private String tinyUrl;
	
	//url where controller will redirect 
	// this is set to unique true why ? because we don't want to create 100 different tiny urls for same request
	@Column(name="long_url",nullable = false,unique = true)
	private String longUrl;
}
