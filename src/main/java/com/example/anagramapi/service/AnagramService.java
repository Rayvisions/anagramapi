package com.example.anagramapi.service;

import com.example.anagramapi.model.SubmissionRecord;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class AnagramService {

    private final List<SubmissionRecord> memory = new ArrayList<>();

    public List<List<String>> solve(String[] strs) {
        long start = System.currentTimeMillis();

        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }

            StringBuilder key = new StringBuilder();
            for (int c : count) key.append(c).append('#');

            map.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(s);
        }

        List<List<String>> result = new ArrayList<>(map.values());
        long elapsed = System.currentTimeMillis() - start;

        memory.add(new SubmissionRecord(
                LocalDateTime.now(),
                Arrays.asList(strs),
                elapsed,
                result
        ));

        return result;
    }

    public List<SubmissionRecord> getAll() {
        return memory;
    }
}
