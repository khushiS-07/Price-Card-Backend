package com.example.demo.service;

import com.example.demo.dto.SuscriptionCardDTO;
import com.example.demo.dto.SuscriptionCardResponse;

public interface SCardService {
	
	public SuscriptionCardResponse getSCards(int pageNumber, int size);
	
	public SuscriptionCardDTO getSCardById(Long sCardId);
	
	public SuscriptionCardDTO addSCard(SuscriptionCardDTO suscriptionCardDTO);
	
	public SuscriptionCardDTO deleteSCard(Long sCardId);
	
	public SuscriptionCardDTO updateSCard(Long sCardId, SuscriptionCardDTO suscriptionCardDTO);

}
