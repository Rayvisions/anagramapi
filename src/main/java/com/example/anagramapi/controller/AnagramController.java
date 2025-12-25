package com.example.anagramapi.controller;

import com.example.anagramapi.model.SubmissionRecord;
import com.example.anagramapi.service.AnagramService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/solution")
public class AnagramController {

    private final AnagramService service;

    public AnagramController(AnagramService service) {
        this.service = service;
    }

    @PostMapping
    public List<List<String>> post(@RequestBody Map<String, List<String>> body) {
        List<String> strs = body.get("strs");
        return service.solve(strs.toArray(new String[0]));
    }

    @GetMapping
    public List<SubmissionRecord> get() {
        return service.getAll();
    }
}
