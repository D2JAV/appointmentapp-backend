
package com.health.controller;

import com.health.model.Laboratory;
import com.health.service.ILaboratoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/laboratories")
@RequiredArgsConstructor
public class LaboratoryController {

    private final ILaboratoryService laboratoryService;
    @GetMapping
    public ResponseEntity<List<Laboratory>> findAll() {
        List<Laboratory> list = laboratoryService.findAll();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}