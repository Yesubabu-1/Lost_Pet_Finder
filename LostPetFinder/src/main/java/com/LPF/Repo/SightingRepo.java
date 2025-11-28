package com.LPF.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.LPF.Model.Sighting;
import java.util.List;

public interface SightingRepo extends JpaRepository<Sighting, Long> {
    List<Sighting> findByPetId(Long petId);
}
