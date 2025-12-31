package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.SuscriptionCardDTO;
import com.example.demo.dto.SuscriptionCardResponse;
import com.example.demo.service.SCardService;

@RestController
@RequestMapping("api/v1")
public class SCardController {
	
	@Autowired
	private SCardService sCardService;
	
	
	@GetMapping("/s-cards")
	ResponseEntity<SuscriptionCardResponse> getSCards(
			@RequestParam(name = "pn", defaultValue = "0") int pageNumber, 
		 	@RequestParam(name ="s", defaultValue = "10") int size
			){
		SuscriptionCardResponse sCardResponse = sCardService.getSCards(pageNumber, size);
		return ResponseEntity.ok().body(sCardResponse);
	}
	
	
	@GetMapping("/s-card/{sCardId}")
	ResponseEntity<SuscriptionCardDTO> getSCardById(@PathVariable("sCardId") Long sCardId){
		SuscriptionCardDTO oneSCard = sCardService.getSCardById(sCardId);
		return ResponseEntity.accepted().body(oneSCard);
	}
	
	
	@PostMapping("/add-scards")
	ResponseEntity<SuscriptionCardDTO> addSCard(@RequestBody SuscriptionCardDTO suscriptionCardDTO){
		SuscriptionCardDTO sCardAdded = sCardService.addSCard(suscriptionCardDTO);
		return ResponseEntity.ok().body(sCardAdded);
	}
	
	
	@DeleteMapping("/delete-scard/{sCardId}")
	ResponseEntity<SuscriptionCardDTO> deleteSCard(@PathVariable("sCardId") Long sCardId){
		SuscriptionCardDTO sCardDeleted = sCardService.deleteSCard(sCardId);
		return ResponseEntity.ok().body(sCardDeleted);
	}
	
	
	@PutMapping("update-scard/{sCardId}")
	ResponseEntity<SuscriptionCardDTO> updateSCard(@PathVariable("sCardId") Long sCardId, @RequestBody SuscriptionCardDTO suscriptionCardDTO){
		SuscriptionCardDTO updatedScard = sCardService.updateSCard(sCardId, suscriptionCardDTO);
		return ResponseEntity.ok().body(updatedScard);
	}
	


}
