package com.project.digital.service;

import com.project.digital.model.Student;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class PredictionService {

    public Map<String, Object> predict(Student student) {

        double score = (student.getDsa() * 0.4) +
                       (student.getProjects() * 0.3) +
                       (student.getCgpa() * 10 * 0.3);

        Map<String, Object> response = new HashMap<>();

        if (score > 75) {
            response.put("placementChance", "HIGH");
            response.put("suggestion", "You are placement ready 🚀");
        } else if (score > 50) {
            response.put("placementChance", "MEDIUM");
            response.put("suggestion", "Improve DSA and projects");
        } else {
            response.put("placementChance", "LOW");
            response.put("suggestion", "Focus on basics and practice more");
        }

        response.put("score", score);

        return response;
    }
}
