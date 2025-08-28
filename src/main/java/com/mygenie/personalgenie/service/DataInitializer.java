// src/main/java/com/mygenie/personalgenie/service/DataInitializer.java
package com.mygenie.personalgenie.service;

import com.mygenie.personalgenie.model.Belief;
import com.mygenie.personalgenie.repository.BeliefRepository; // Changed import to the Spring Data JDBC interface
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component // Marks this as a Spring component, so it's managed by the Spring context
public class DataInitializer implements CommandLineRunner {

    private final BeliefRepository beliefRepository; // Injected Spring Data JDBC repository
    private final Random random = new Random();

    /**
     * Constructor for dependency injection. Spring will provide the BeliefRepository instance.
     */
    public DataInitializer(BeliefRepository beliefRepository) {
        this.beliefRepository = beliefRepository;
    }

    /**
     * This method runs automatically when the Spring application starts.
     * It checks if the 'belief' table is empty and, if so, loads data from the CSV.
     */
    @Override
    public void run(String... args) throws Exception {
        // Use count() method provided by CrudRepository to check if table is empty
        if (beliefRepository.count() == 0) {
            System.out.println("Loading initial data from CSV...");
            loadDataFromCsv();
            System.out.println("Data loading complete. Total beliefs: " + beliefRepository.count());
        } else {
            System.out.println("Database already contains data, skipping CSV loading.");
        }
    }

    /**
     * Reads data from the 'aloa.xlsx - Sheet1.csv' file and saves it to the database.
     */
    private void loadDataFromCsv() {
        List<Belief> beliefsToSave = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new InputStreamReader(new ClassPathResource("aloaSheet.csv").getInputStream()))) {
            String[] line;
            boolean firstLineSkipped = false; // Flag to skip the header row

            while ((line = reader.readNext()) != null) {
                if (!firstLineSkipped) {
                    firstLineSkipped = true;
                    continue; // Skip the first header line (e.g., "LB(Repetition),,,EB,")
                }

                // Skip completely empty lines or lines with only whitespace in the first column
                if (line.length == 0 || (line.length > 0 && line[0] != null && line[0].trim().isEmpty())) {
                    continue;
                }

                String lb = line.length > 0 && line[0] != null ? line[0].trim() : "";
                String eb = line.length > 3 && line[3] != null ? line[3].trim() : ""; // EB is in the 4th column (index 3)

                // Logic to parse different types of entries from your CSV
                if (!lb.isEmpty() && !eb.isEmpty()) {
                    // Standard Limiting Belief -> Empowering Belief pair
                    beliefsToSave.add(new Belief(null, lb, eb)); // ID is null for new inserts, will be auto-generated
                } else if (!lb.isEmpty() && lb.startsWith("Why")) {
                    // "Why" questions are treated as empowering beliefs
                    beliefsToSave.add(new Belief(null, null, lb));
                } else if (!lb.isEmpty() && (lb.startsWith("I'm going to") || lb.startsWith("Experiencing love") || lb.startsWith("Solving Leetcode") || lb.startsWith("Learning to make money"))) {
                    // Specific goals are treated as empowering beliefs
                    beliefsToSave.add(new Belief(null, null, lb));
                }
                // You can add more parsing logic here for other sections of your CSV if needed
            }
            // Use saveAll() method provided by CrudRepository to save all beliefs efficiently
            beliefRepository.saveAll(beliefsToSave);
        } catch (IOException | CsvValidationException e) {
            System.err.println("Error loading CSV data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}