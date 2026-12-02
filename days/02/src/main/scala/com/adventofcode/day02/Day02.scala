package com.adventofcode.day02

import kyo.*

object Part1 extends KyoApp:
    run {
        for {
            program <- programFrom("roygbv")
            input <- readFrom(Path(args.head))
            result <- program.nexts(input)
        } yield result.stepsTaken
    }