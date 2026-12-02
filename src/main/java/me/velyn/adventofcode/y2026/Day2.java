package me.velyn.adventofcode.y2026;

import static picocli.CommandLine.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

import org.apache.commons.lang3.*;
import org.apache.commons.lang3.math.*;

import me.velyn.adventofcode.y2025.*;

@Command(name = "day2")
public class Day2 implements Puzzle2025<Integer, Integer> {

    private final String TEMPLATE = "roygbv";

    @Option(names = {"-f", "--file"},
            defaultValue = "etc/inputs/2026/day2.example.txt")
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
        var instructions = getInstructions(input);

        int currentPosOnTemplate = 0;
        int distanceTravelled = 0;

        for (char instruction : instructions) {
            int instructionPos = TEMPLATE.indexOf(instruction);
            int posDiff = instructionPos - currentPosOnTemplate;
            if (verbose) {
                System.out.printf("Going to Instruction %c. Cur Pos %d, Target Pos %d, Diff %d%n",
                        instruction, currentPosOnTemplate, instructionPos, posDiff);
            }
            distanceTravelled = distanceTravelled + posDiff;
            if (instructionPos <= currentPosOnTemplate) {
                distanceTravelled += TEMPLATE.length();
                if (verbose) {
                    System.out.printf("Adding %d because we need a new template%n", TEMPLATE.length());
                }
            }
            currentPosOnTemplate = instructionPos;
        }
        System.out.printf("The robot travelled a total distance of %d", distanceTravelled);
        return distanceTravelled;
    }

    @Override
    public Integer part2(Path input, boolean verbose) throws IOException {
        var instructions = getInstructions(input);

        Map<Character, AtomicInteger> instructionCounter = new HashMap<>();
        for (var inst : instructions) {
            instructionCounter.computeIfAbsent(inst, i -> new AtomicInteger()).incrementAndGet();
        }
        if (verbose) {
            System.out.printf("Instructions and their counts: %s%n", instructionCounter);
        }

        int distanceTravelled = 0;
        int currentPosOnTemplate = 0;
        char currInstruction = TEMPLATE.charAt(0);
        for (int i = 0; i < TEMPLATE.length(); i++) {
            int count = instructionCounter.getOrDefault(currInstruction, new AtomicInteger(0)).get();
            int instructionPos = TEMPLATE.indexOf(currInstruction);

            if (count > 0) {
                int posDiff = instructionPos - currentPosOnTemplate;
                if (instructionPos <= currentPosOnTemplate) {
                    posDiff += TEMPLATE.length();
                }
                distanceTravelled += posDiff + (count - 1) * TEMPLATE.length();
                if (verbose) {
                    System.out.printf("Going to Instruction %c %d times. Arrival distance %d, total %d%n",
                            currInstruction, count, posDiff, distanceTravelled);
                }
                currentPosOnTemplate = instructionPos;
            }

            var newIndex = instructionPos - 1;
            if (newIndex < 0) {
                newIndex += TEMPLATE.length();
            }
            currInstruction = TEMPLATE.charAt(newIndex);
        }

        System.out.printf("The robot travelled a total distance of %d%n", distanceTravelled);
        return distanceTravelled;
    }

    private List<Character> getInstructions(Path input) throws IOException {
        List<Character> instructions = new ArrayList<>();
        for (String line : Files.readAllLines(input)) {
            for (char c : line.toCharArray()) {
                instructions.add(c);
            }
        }
        return instructions;
    }
}
