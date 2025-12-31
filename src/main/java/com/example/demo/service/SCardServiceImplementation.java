package com.example.demo.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.SuscriptionCardDTO;
import com.example.demo.dto.SuscriptionCardResponse;
import com.example.demo.exception.NotFoundException;
import com.example.demo.modal.SuscriptionCard;
import com.example.demo.repo.SCardRepository;

@Service
public class SCardServiceImplementation implements SCardService{

	@Autowired
	private SCardRepository sCardRepo;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public SuscriptionCardResponse getSCards(int pageNumber, int size) {
		Pageable pageRequest = PageRequest.of(pageNumber, size);
		Page<SuscriptionCard> sCards = sCardRepo.findAll(pageRequest);
		List<SuscriptionCardDTO> convertedSCards = sCards.stream()
				.map(cat -> modelMapper.map(cat, SuscriptionCardDTO.class))
				.toList();
		
		SuscriptionCardResponse sCardResponse = new SuscriptionCardResponse();
		
		sCardResponse.setContent(convertedSCards);
		sCardResponse.setTotalElement(sCards.getTotalElements());
		sCardResponse.setTotalPages(sCards.getTotalPages());
		sCardResponse.setNumber(sCards.getNumber());
		sCardResponse.setSize(sCards.getSize());
		sCardResponse.setTotalNumberOfElements(sCards.getNumberOfElements());
		sCardResponse.setIslastPage(sCards.isLast());
		return sCardResponse;
	}

	@Override
	public SuscriptionCardDTO getSCardById(Long sCardId) {
		SuscriptionCard forOneCard = sCardRepo.findById(sCardId)
				.orElseThrow(()-> new NotFoundException("Card not found with" + sCardId + "id"));
		return modelMapper.map(forOneCard, SuscriptionCardDTO.class);
	}

	
	@Override
	public SuscriptionCardDTO addSCard(SuscriptionCardDTO suscriptionCardDTO) {
		SuscriptionCard forAdded =modelMapper.map(suscriptionCardDTO, SuscriptionCard.class);
		
		//Calculate discounted price
		if (forAdded.getSCardPrice() != null && forAdded.getSCardDiscount() != null) {
			Double discountAmount =
					forAdded.getSCardPrice() * forAdded.getSCardDiscount() / 100;
			Double actualPrice =
					forAdded.getSCardPrice() - discountAmount;
			forAdded.setSCardActualPrice(actualPrice);
		}
		sCardRepo.save(forAdded);
		return modelMapper.map(forAdded, SuscriptionCardDTO.class);
	}


	@Override
	public SuscriptionCardDTO deleteSCard(Long sCardId) {
		SuscriptionCard forDelete = sCardRepo.findById(sCardId)
				.orElseThrow(()-> new NotFoundException("Card not found with" + sCardId + "id"));
		sCardRepo.deleteById(sCardId);
		return modelMapper.map(forDelete, SuscriptionCardDTO.class);
	}

	
	@Override
	public SuscriptionCardDTO updateSCard(Long sCardId, SuscriptionCardDTO suscriptionCardDTO) {
		SuscriptionCard forUpdated = sCardRepo.findById(sCardId)
				.orElseThrow(() -> new NotFoundException("Card not found with " + sCardId + " id"));
		
		forUpdated.setIcon(suscriptionCardDTO.getIcon());
		forUpdated.setSCardName(suscriptionCardDTO.getSCardName());
		forUpdated.setSCardPrice(suscriptionCardDTO.getSCardPrice());
		forUpdated.setSCardDiscount(suscriptionCardDTO.getSCardDiscount());
		forUpdated.setSCardDescription(suscriptionCardDTO.getSCardDescription());
		forUpdated.setSCardDetails(suscriptionCardDTO.getSCardDetails());
		forUpdated.setSCardBuyButton(suscriptionCardDTO.getSCardBuyButton());

		//calculate discounted price
		if (forUpdated.getSCardPrice() != null && forUpdated.getSCardDiscount() != null) {
			Double discountAmount =
					forUpdated.getSCardPrice() * forUpdated.getSCardDiscount() / 100;
			Double actualPrice =
					forUpdated.getSCardPrice() - discountAmount;
			forUpdated.setSCardActualPrice(actualPrice);
		}
		SuscriptionCard updated = sCardRepo.save(forUpdated);
		return modelMapper.map(updated, SuscriptionCardDTO.class);
	}


}

