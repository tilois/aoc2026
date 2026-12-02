package com.adventofcode.day02

import kyo.*

object Program:
    type Execution = Program < Abort[String]

    def from(input: String): Program.Execution = for {
        _ <- Abort.when(input.isEmpty)("Cannot create program for empty input!")
    } yield Program(input, input.head, endlesslyLoop(input), List.empty)
        


case class Program(initial: String, current: Char, stream: Stream[Char, Abort[String]], steps: List[Int] = List.empty):

    def next(cmd: Char): Program.Execution = for {
        _ <- Abort.unless(initial contains cmd)(s"Can't execute command '$cmd' for program '$initial'")
        extraSteps = if cmd == current then 1 else 0
        taken <- stream.drop(extraSteps).takeWhilePure(_ != cmd).run.map(_.mkString)
        stepsTaken = taken.size + extraSteps
    } yield this.copy(current = cmd, stream = stream.drop(stepsTaken), steps = steps :+ stepsTaken)
    
    def nexts(cmds: String): Program.Execution = cmds.toList.foldLeft(this: Program.Execution)((cur, cmd) => 
        cur.map(_.next(cmd)))
    
    def stepsTaken: Int = steps.sum

    def optimizeInputForMaxLength(input: String): String =
        val preference = initial.head +: initial.tail.reverse
        input.toList.sorted(using Ordering.by[Char, Int](ch => preference.indexOf(ch))).mkString
