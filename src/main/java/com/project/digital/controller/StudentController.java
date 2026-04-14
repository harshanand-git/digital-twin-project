package com.project.digital.controller;

import com.project.digital.model.Student;
import com.project.digital.service.PredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private PredictionService service;

    @PostMapping("/predict")
    public Map<String, Object> predict(@RequestBody Student student) {
        return service.predict(student);
    }
}
