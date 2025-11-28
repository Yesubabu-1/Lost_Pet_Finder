package com.LPF.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.LPF.Model.Pet;
import java.util.List;

public interface PetRepo extends JpaRepository<Pet, Long> {
    List<Pet> findByStatus(String status);
}
