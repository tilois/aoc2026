package com.adventofcode.day02

import kyo.* 
import kyo.test.*

class Day02_Examples extends Test[Any]:
    val exampleInput = "roygbv"
    val example = Program.from(exampleInput)

    "Examples Part #1" - {
        "Example #3: Program 'obbvb'" in {
            for {
                program <- example
                result <- program.nexts("obbvb")
            } yield assert(result.stepsTaken == 16)
        }

        "Example #3: Program 'roygbv'" in {
            for {
                program <- example
                result <- program.nexts("roygbv")
            } yield assert(result.stepsTaken == 11)
        }

        "Example #3: Program 'vbgyor'" in {
            for {
                program <- example
                result <- program.nexts("vbgyor")
            } yield assert(result.stepsTaken == 30)
        }

        "Example #3: Program 'vvvvvv'" in {
            for {
                program <- example
                result <- program.nexts("vvvvvv")
            } yield assert(result.stepsTaken == 35)
        }
    }

    "Examples Part #2" - {
        "Example #1: Program 'rybryb'" in {
            for {
                program <- example
                newInput = program.optimizeInputForMaxLength("rybryb")
                program <- example
                result <- program.nexts(newInput)
            } yield {
                assert("rrbbyy" == newInput)
                assert(result.stepsTaken == 32)
            }
        }

        "Example #2: Program 'vrvbvg'" in {
            for {
                program <- example
                newInput = program.optimizeInputForMaxLength("vrvbvg")
                program <- example
                result <- program.nexts(newInput)
            } yield {
                assert("rvvvbg" == newInput)
                assert(result.stepsTaken == 33)
            }
        }

        "Example #3: Program 'groovyyoyo'" in {
            for {
                program <- example
                newInput = program.optimizeInputForMaxLength("groovyyoyo")
                program <- example
                result <- program.nexts(newInput)
            } yield assert(result.stepsTaken == 55)
        }

        "Example #4: Program 'roygbvroygbvroygbv'" in {
            for {
                program <- example
                newInput = program.optimizeInputForMaxLength("roygbvroygbvroygbv")
                program <- example
                result <- program.nexts(newInput)
            } yield assert(result.stepsTaken == 103)
        }

    }
    
    "Edge cases" - {
        "Not existing command 'a'" in {
            Abort.run(example.map(_.nexts("a"))).map: result =>
                assert(result.isFailure)
                assert(result.failure.get.contains("Can't execute command"))
        }

        "No program" in {
            Abort.run(Program.from("").map(_.nexts("obbvb"))).map: result =>
                assert(result.isFailure)
                assert(result.failure.get.contains("Cannot create program for empty input"))
        }

        "The program is endless, dropping lots of values doesn't end the program" in {
            endlesslyLoop("1234567890")
                .drop(10000)
                .take(4)
                .run.map(_.mkString)
                .map: list =>
                    assert(list == "1234")
            }
    }