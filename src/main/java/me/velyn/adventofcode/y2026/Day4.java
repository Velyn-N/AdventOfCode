package me.velyn.adventofcode.y2026;

import static picocli.CommandLine.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.lang3.*;

import me.velyn.adventofcode.y2025.*;

@Command(name = "day4")
public class Day4 implements Puzzle2025<Integer, Integer> {

    private static final char UNKNOWN = '?';

    @Option(names = {"-f", "--file"},
            defaultValue = "etc/inputs/2026/day4.example.txt")
    private Path inputFile;

    @Option(names = {"-v", "--verbose"})
    private boolean verbose;

    @Override
    public Integer call() throws Exception {
        part1(inputFile, verbose);
        System.out.println();
        part2(inputFile, verbose);
        return 0;
    }

    @Override
    public Integer part1(Path input, boolean verbose) throws IOException {
        List<String> barcodes = Files.readAllLines(input);

        int totalInstructions = 0;
        for (String barcode : barcodes) {
            int instructions = minInstructions(barcode);
            if (verbose) {
                System.out.printf("%s needs %d instructions%n", barcode, instructions);
            }
            totalInstructions += instructions;
        }

        System.out.printf("The barcodes need a total of %d instructions%n", totalInstructions);
        return totalInstructions;
    }

    @Override
    public Integer part2(Path input, boolean verbose) throws IOException {
        int totalInstructions = minInstructions(String.join("", Files.readAllLines(input)));
        System.out.printf("The barcodes combined into one need a total of %d instructions%n", totalInstructions);
        return totalInstructions;
    }

    private int minInstructions(String barcode) {
        for (int k = 1; k < barcode.length(); k++) {
            if (fitsLength(barcode, k)) {
                return k;
            }
        }
        return barcode.length();
    }

    private boolean fitsLength(String barcode, int k) {
        List<Character> slots = IntStream.range(0, k)
                .mapToObj(i -> UNKNOWN)
                .collect(Collectors.toCollection(ArrayList::new));

        for (int i = 0; i < barcode.length(); i++) {
            char color = barcode.charAt(i);
            if (color == UNKNOWN) {
                continue;
            }
            int slot = i % k;
            if (slots.get(slot) == UNKNOWN) {
                slots.set(slot, color);
            } else if (slots.get(slot) != color) {
                return false;
            }
        }
        return true;
    }
}
