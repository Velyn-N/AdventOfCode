package me.velyn.adventofcode.y2026;

import picocli.CommandLine.Command;

@Command(
        name = "2026",
        subcommands = {
                Day1.class,
                Day2.class,
                Day4.class
        }
)
public class CliCommand2026 {
}
