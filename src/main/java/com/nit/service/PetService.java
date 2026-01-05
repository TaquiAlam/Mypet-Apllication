package com.nit.service;


import com.nit.model.Pet;
import com.nit.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    // CREATE
    public Pet addPet(Pet pet) {
        return petRepository.save(pet);
    }

    // READ ALL
    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    // READ BY ID
    public Pet getPetById(Long id) {
        return petRepository.findById(id).orElse(null);
    }

    // UPDATE
    public Pet updatePet(Long id, Pet newPet) {
        Pet pet = petRepository.findById(id).orElse(null);
        if (pet != null) {
            pet.setName(newPet.getName());
            pet.setType(newPet.getType());
            pet.setAge(newPet.getAge());
            return petRepository.save(pet);
        }
        return null;
    }

    // DELETE
    public void deletePet(Long id) {
        petRepository.deleteById(id);
    }
}
