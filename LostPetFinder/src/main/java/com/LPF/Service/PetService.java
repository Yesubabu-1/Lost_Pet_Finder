package com.LPF.Service;

import com.LPF.Model.Pet;
import com.LPF.Repo.PetRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PetService {

    private final PetRepo repo;

    public PetService(PetRepo repo) {
        this.repo = repo;
    }

    public Pet savePet(Pet pet) {
        pet.setStatus("MISSING");
        return repo.save(pet);
    }

    public List<Pet> getAllMissingPets() {
        return repo.findByStatus("MISSING");
    }

    public Pet getPetById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Pet updatePetStatus(Long id, String status) {
        Pet pet = repo.findById(id).orElse(null);
        if (pet != null) {
            pet.setStatus(status);
            return repo.save(pet);
        }
        return null;
    }
}
