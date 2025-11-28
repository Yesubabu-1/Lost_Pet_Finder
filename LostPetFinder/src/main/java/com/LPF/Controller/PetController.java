package com.LPF.Controller;

import com.LPF.Model.Pet;
import com.LPF.Service.ImageUploadService;
import com.LPF.Service.PetService;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetController {

    private final PetService petService;
    private final ImageUploadService uploadService;

    public PetController(PetService petService, ImageUploadService uploadService) {
        this.petService = petService;
        this.uploadService = uploadService;
    }

    @PostMapping("/reportMissing")
    public Pet reportMissing(
            @RequestParam String name,
            @RequestParam String type,
            @RequestParam String color,
            @RequestParam Integer age,
            @RequestParam String description,
            @RequestParam String lostLocation,
            @RequestParam String ownerContact,
            @RequestParam("image") MultipartFile image
    ) throws IOException {

        String imagePath = uploadService.saveImage(image);

        Pet pet = new Pet(name, type, color, age, description,
                lostLocation, imagePath, ownerContact, "MISSING");

        return petService.savePet(pet);
    }

    @GetMapping("/missing")
    public List<Pet> getMissingPets() {
        return petService.getAllMissingPets();
    }

    @GetMapping("/{id}")
    public Pet getPet(@PathVariable Long id) {
        return petService.getPetById(id);
    }

    @PutMapping("/{id}/updateStatus")
    public Pet updateStatus(@PathVariable Long id, @RequestParam String status) {
        return petService.updatePetStatus(id, status);
    }
}
