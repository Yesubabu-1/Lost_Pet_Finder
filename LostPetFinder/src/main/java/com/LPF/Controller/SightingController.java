package com.LPF.Controller;

import com.LPF.Model.Sighting;
import com.LPF.Service.ImageUploadService;
import com.LPF.Service.SightingService;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/sightings")
public class SightingController {

    private final SightingService service;
    private final ImageUploadService uploadService;

    public SightingController(SightingService service, ImageUploadService uploadService) {
        this.service = service;
        this.uploadService = uploadService;
    }

    @PostMapping("/report")
    public Sighting reportSighting(
            @RequestParam Long petId,
            @RequestParam String location,
            @RequestParam String description,
            @RequestParam("image") MultipartFile image
    ) throws IOException {

        String imagePath = uploadService.saveImage(image);

        Sighting sighting = new Sighting(petId, location, description, imagePath);
        return service.saveSighting(sighting);
    }

    @GetMapping("/{petId}")
    public List<Sighting> getSightings(@PathVariable Long petId) {
        return service.getSightingsByPet(petId);
    }
}
