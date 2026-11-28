package com.pms.patientservice.controller;

import com.pms.patientservice.dto.PatientResponseDTO;
import com.pms.patientservice.service.PatientSerivce;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientSerivce patientSerivce;

    public PatientController(PatientSerivce patientSerivce) {
        this.patientSerivce = patientSerivce;
    }

    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> getPatients(){
        List<PatientResponseDTO> patientResponseDTOS = patientSerivce.getPatients();
        return ResponseEntity.ok(patientResponseDTOS);
    }
}
