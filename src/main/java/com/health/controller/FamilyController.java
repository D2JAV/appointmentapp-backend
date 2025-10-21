// Archivo: src/main/java/com/health/controller/FamilyController.java

package com.health.controller;

import com.health.model.Family;
import com.health.service.IFamilyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/families")
@RequiredArgsConstructor
public class FamilyController {

    private final IFamilyService familyService;

    @GetMapping
    public ResponseEntity<List<Family>> findAll() {
        List<Family> list = familyService.findAll();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}