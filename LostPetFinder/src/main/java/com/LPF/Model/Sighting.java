package com.LPF.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Sighting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long petId;
    private String location;
    private String description;
    private String imagePath;

    private LocalDateTime dateReported;

    public Sighting() {
        this.dateReported = LocalDateTime.now();
    }

    public Sighting(Long petId, String location, String description, String imagePath) {
        this.petId = petId;
        this.location = location;
        this.description = description;
        this.imagePath = imagePath;
        this.dateReported = LocalDateTime.now();
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getPetId() {
		return petId;
	}

	public void setPetId(Long petId) {
		this.petId = petId;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	public LocalDateTime getDateReported() {
		return dateReported;
	}

	public void setDateReported(LocalDateTime dateReported) {
		this.dateReported = dateReported;
	}

}
