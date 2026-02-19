package com.urlshorter.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor //JPA entity oluşturuken bunu kullanır
@AllArgsConstructor
@Builder
public class urlEntity {
	//nullable : boş olamaz demek
	//unique : true ise benzersiz olacak
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String originalUrl;
	
	@Column(unique = true, nullable = false)
	private String shortCode;
	
	@Column(nullable = false)
	private LocalDateTime createdAt;
	
	@Column(nullable = false)
	private Long clickCount;
	
	private LocalDateTime expirationDate;
}
