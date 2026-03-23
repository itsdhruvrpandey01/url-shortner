package com.url.shortner.shortening.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.url.shortner.shortening.model.URLMapping;

public interface URlMappingRepository extends JpaRepository<URLMapping, Long>{
	Optional<URLMapping> findByTinyUrl(String tinyUrl);
	Optional<URLMapping> findByLongUrl(String longUrl);
}
