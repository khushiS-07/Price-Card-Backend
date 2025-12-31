package com.example.demo.modal;

import java.util.Set;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
 
@Entity
@Data
public class SuscriptionCard {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long sCardId;
	
	private String icon;
	
	private String sCardName;
	
	private Double sCardPrice;
	
	private Double sCardDiscount;
	
	private Double sCardActualPrice; 
	
	private String sCardDescription;
	
	@ElementCollection(fetch = FetchType.EAGER)
	private Set<String> sCardDetails;
	
	private String sCardBuyButton;
	
	
	

}
