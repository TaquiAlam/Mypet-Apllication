package com.nit.controller;

import com.nit.model.Pet;
import com.nit.service.PetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


	

	
	@RestController
	@RequestMapping("/api/pets")
	public class PetController {

	    private final PetService petService;

	    public PetController(PetService petService) {
	        this.petService = petService;
	    }

	    // CREATE
	    @PostMapping
	    public Pet createPet(@RequestBody Pet pet) {
	        return petService.addPet(pet);
	    }

	    // READ ALL
	    @GetMapping
	    public List<Pet> getAllPets() {
	        return petService.getAllPets();
	    }

	    // READ BY ID
	    @GetMapping("/{id}")
	    public Pet getPet(@PathVariable Long id) {
	        return petService.getPetById(id);
	    }

	    // UPDATE
	    @PutMapping("/{id}")
	    public Pet updatePet(@PathVariable Long id, @RequestBody Pet pet) {
	        return petService.updatePet(id, pet);
	    }

	    // DELETE
	    @DeleteMapping("/{id}")
	    public String deletePet(@PathVariable Long id) {
	        petService.deletePet(id);
	        return "Pet deleted successfully";
	    }
	}
