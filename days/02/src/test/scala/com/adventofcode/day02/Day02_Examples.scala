package com.adventofcode.day02

import kyo.* 
import kyo.test.*

class Day02_Examples extends Test[Any]:
    val example = FulminatingFarmland.programFrom("roygbv")

    "Examples" - {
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
    
    "Edge cases" - {
        "Not existing command 'a'" in {
            Abort.run(example.map(_.nexts("a"))).map: result =>
                assert(result.isFailure)
                assert(result.failure.get.contains("Can't execute command"))
        }

        "No program" in {
            Abort.run(FulminatingFarmland.programFrom("").map(_.nexts("obbvb"))).map: result =>
                assert(result.isFailure)
                assert(result.failure.get.contains("Cannot create program for empty input"))
        }

        "The program is endless, dropping lots of values doesn't end the program" in {
            FulminatingFarmland.endlesslyLoop("1234567890")
                .drop(10000)
                .take(4)
                .run.map(_.mkString)
                .map: list =>
                    assert(list == "1234")
            }
    }