package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173") // <-- Add this line!
public class DirectorateDivisionController {
    private final DirectorateRepository directorateRepo;
    private final DivisionRepository divisionRepo;

    public DirectorateDivisionController(DirectorateRepository dirRepo, DivisionRepository divRepo) {
        this.directorateRepo = dirRepo;
        this.divisionRepo = divRepo;
    }

    @GetMapping("/directorates")
    public List<Directorate> getAllDirectorates() {
        return directorateRepo.findAll();
    }

    @GetMapping("/divisions")
    public List<Division> getAllDivisions() {
        return divisionRepo.findAll();
    }

    @GetMapping("/divisions/by-directorate/{directorateId}")
    public List<Division> getDivisionsByDirectorate(@PathVariable Long directorateId) {
        return divisionRepo.findByDirectorate_DirectorateId(directorateId);
    }
}
