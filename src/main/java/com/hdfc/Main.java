package com.hdfc;

import java.io.*;
import java.net.URL;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        try {
            // Load input.txt from resources
            URL inputUrl = Main.class.getClassLoader().getResource("input.txt");
            if (inputUrl == null) {
                System.err.println("Error: input.txt not found in resources.");
                return;
            }

            List<String> lines = Files.readAllLines(Paths.get(inputUrl.toURI()));
            String content = String.join(" ", lines);

            // Normalize: lowercase and remove punctuation
            content = content.toLowerCase().replaceAll("[^a-z\\s]", " ");

            // Split into words
            String[] words = content.split("\\s+");

            // Count word frequencies
            Map<String, Integer> wordCounts = new HashMap<>();
            for (String word : words) {
                if (!word.isEmpty()) {
                    wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
                }
            }

            // Sort by frequency (descending)
            List<Map.Entry<String, Integer>> sorted = wordCounts.entrySet()
                    .stream()
                    .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                    .collect(Collectors.toList());

            // Create output directory
            Path outputDir = Paths.get("target/output");
            Files.createDirectories(outputDir);

            // Write results to output.txt
            Path outputFile = outputDir.resolve("output.txt");
            try (BufferedWriter writer = Files.newBufferedWriter(outputFile)) {
                for (Map.Entry<String, Integer> entry : sorted) {
                    writer.write(entry.getKey() + ": " + entry.getValue());
                    writer.newLine();
                }
            }

            System.out.println("✅ Word frequency analysis written to: " + outputFile.toAbsolutePath());

        } catch (Exception e) {
            System.err.println("❌ Error occurred:");
            e.printStackTrace();
        }
    }
}
