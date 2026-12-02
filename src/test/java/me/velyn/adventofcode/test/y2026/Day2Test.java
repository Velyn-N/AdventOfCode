package me.velyn.adventofcode.test.y2026;

import java.io.*;
import java.nio.file.*;

import org.junit.jupiter.api.*;

import me.velyn.adventofcode.test.y2025.*;
import me.velyn.adventofcode.y2025.*;
import me.velyn.adventofcode.y2026.*;
import me.velyn.adventofcode.y2026.Day2;

public class Day2Test {

    protected final Puzzle2025<Integer, Integer> puzzle;
    private final Path inputFile;
    private final Integer expectedPart1;
    private final Path inputFilePart2;
    private final Integer expectedPart2;

    public Day2Test() {
        this.puzzle = new Day2();
        this.inputFile = Path.of("etc/inputs/2026/day2.example.txt");
        this.expectedPart1 = 11;
        this.inputFilePart2 = Path.of("etc/inputs/2026/day2_2.example.txt");
        this.expectedPart2 = 103;
    }

    @Test
    public void runDefaultTest1() throws IOException {
        Integer result = puzzle.part1(inputFile, true);
        Assertions.assertEquals(expectedPart1, result);
    }

    @Test
    public void runDefaultTest2() throws IOException {
        Integer result = puzzle.part2(inputFilePart2, true);
        Assertions.assertEquals(expectedPart2, result);
    }
}
