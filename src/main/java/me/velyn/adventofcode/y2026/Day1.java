package me.velyn.adventofcode.y2026;

import me.velyn.adventofcode.y2025.Puzzle2025;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import static picocli.CommandLine.Command;
import static picocli.CommandLine.Option;

@Command(name = "day1")
public class Day1 implements Puzzle2025<Integer, Integer> {

    @Option(names = {"-f", "--file"},
            defaultValue = "etc/inputs/2026/day1.example.txt")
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
        int result = processInOrderOf(input, verbose, Comparator.comparingInt((Map.Entry<Integer, AtomicInteger> e) -> e.getValue().get()).reversed());
        System.out.printf("The three most common IDs multiplied are %d%n", result);
        return result;
    }

    @Override
    public Integer part2(Path input, boolean verbose) throws IOException {
        int result = processInOrderOf(input, verbose, Comparator.comparingInt((Map.Entry<Integer, AtomicInteger> e) -> e.getValue().get()));
        System.out.printf("The three most uncommon IDs multiplied are %d%n", result);
        return result;
    }

    private int processInOrderOf(Path input, boolean verbose, Comparator<Map.Entry<Integer, AtomicInteger>> orderer) throws IOException {
        Map<Integer, AtomicInteger> counts = new HashMap<>();
        parseInput(input).forEach(line -> {
            counts.computeIfAbsent(line, it -> new AtomicInteger()).incrementAndGet();
        });
        List<Integer> mostCommon = counts.entrySet().stream()
                .sorted(orderer)
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
        int result = 1;
        for (Integer num : mostCommon) {
            if (verbose) {
                System.out.printf("Multiplying %d with %d (appears %d times)%n", result, num, counts.get(num).get());
            }
            result *= num;
        }
        return result;
    }

    private Stream<Integer> parseInput(Path input) throws IOException {
        return Files.readAllLines(input).stream().map(StringUtils::trim).map(NumberUtils::toInt);
    }
}
