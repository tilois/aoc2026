package com.adventofcode.day02

import kyo.*

object Part1 extends KyoApp:
    run {
        for {
            program <- Program.from("roygbv")
            input <- readFrom(Path(args.head))
            result <- program.nexts(input)
        } yield result.stepsTaken
    }

object Part2 extends KyoApp:
    run {
        for {
            program <- Program.from("roygbv")
            input <- readFrom(Path(args.head))
            optimized = program.optimizeInputForMaxLength(input)
            result <- program.nexts(optimized)
        } yield result.stepsTaken
    }