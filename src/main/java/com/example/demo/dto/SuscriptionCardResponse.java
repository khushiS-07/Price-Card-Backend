package com.example.demo.dto;

import java.util.List;

import lombok.Data;

@Data
public class SuscriptionCardResponse {
	
	private List<SuscriptionCardDTO> content;
	private Long totalElement; 
	private int totalPages;
	private int size;
	private int number; 
	private int totalNumberOfElements;
	private boolean islastPage;


}
