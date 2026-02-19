package com.urlshorter.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.urlshorter.Entity.urlEntity;
import java.util.List;

@Repository
public interface UrlRepo extends JpaRepository<urlEntity, Long>{
	
	Optional<urlEntity> findByShortCode(String shortCode);

	

}
