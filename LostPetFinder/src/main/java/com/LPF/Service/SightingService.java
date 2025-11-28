package com.LPF.Service;

import com.LPF.Model.Sighting;
import com.LPF.Repo.SightingRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SightingService {

    private final SightingRepo repo;

    public SightingService(SightingRepo repo) {
        this.repo = repo;
    }

    public Sighting saveSighting(Sighting sighting) {
        return repo.save(sighting);
    }

    public List<Sighting> getSightingsByPet(Long petId) {
        return repo.findByPetId(petId);
    }
}
