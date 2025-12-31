package com.example.demo.dto;

import java.util.Set;

import lombok.Data;

@Data
public class SuscriptionCardDTO {
	
    private long sCardId;
	
	private String icon;
	
	private String sCardName;
	
	private Double sCardPrice;
	
	private Double sCardDiscount;
	
	private Double sCardActualPrice; 
	
	private String sCardDescription;
	
	private Set<String> sCardDetails;
	
	private String sCardBuyButton;
	

}
