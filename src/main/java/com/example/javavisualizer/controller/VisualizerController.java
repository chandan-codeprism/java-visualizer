package com.example.javavisualizer.controller;

import com.example.javavisualizer.model.ExecutionStep;
import com.example.javavisualizer.service.JavaExecutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visualizer")
@CrossOrigin(origins = "*")
public class VisualizerController {

    @Autowired
    private JavaExecutionService executionService;

    @PostMapping("/execute")
    public ResponseEntity<List<ExecutionStep>> executeCode(@RequestBody String code) {
        List<ExecutionStep> steps = executionService.executeJavaCode(code);
        return ResponseEntity.ok(steps);
    }

    @GetMapping("/steps")
    public ResponseEntity<List<ExecutionStep>> getExecutionSteps() {
        List<ExecutionStep> steps = executionService.getExecutionSteps();
        return ResponseEntity.ok(steps);
    }
}
