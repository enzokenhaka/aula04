package com.petshop.Service;

import org.springframework.stereotype.Service;

import com.petshop.Repository.chipRepository;

import java.util.List;
import java.util.Optional;

import com.petshop.demo.Entity.chip;

@Service
public class chipService {
	
	private final chipRepository chipRepository;
	private Object Id;
	public chipService(chipRepository chipRepository) {
		this.chipRepository = chipRepository;
	}
	public chip saveChip (chip chip) {
		return chipRepository.save(chip);
	}
	public chip getChipById(Long id) {
		return chipRepository.findById(id).orElse(null);
	}

	public List<chip> getAllChip(){
		return chipRepository.findAll();	
	}
	
	public chip alteraChip (Long id, chip alteraChip) {
		Optional<chip> existeChip = chipRepository.findById(id);
		if(existeChip.isPresent()) {
			alteraChip.setId(id);
			return chipRepository.save(alteraChip);
		}
		else {
			return null;
		}
	}
	
			public boolean deleteChip (Long id) {
				Optional<chip> existeChip = chipRepository.findById(id);
				if (existeChip.isPresent()) {
					chipRepository.deleteById(id);
					return true;
				} else {
					return false;
		}
		
	 }
			public Long setId() {
				this.Id=Id;
				return null;
			}
}
