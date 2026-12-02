package com.adventofcode.day02

import kyo.*

case class Program(initial: String, current: Char, stream: Stream[Char, Abort[String]], steps: List[Int] = List.empty):
    
    def next(cmd: Char): Execution = for {
        _ <- Abort.unless(initial contains cmd)(s"Can't execute command '$cmd' for program '$initial'")
        extraSteps = if cmd == current then 1 else 0
        taken <- stream.drop(extraSteps).takeWhilePure(_ != cmd).run.map(_.mkString)
        stepsTaken = taken.size + extraSteps
    } yield Program(initial, cmd, stream.drop(stepsTaken), steps :+ stepsTaken)
    
    def nexts(cmds: String): Execution = cmds.toList.foldLeft(this: Execution)((cur, cmd) => 
        cur.map(_.next(cmd)))
    
    def stepsTaken: Int = steps.sum
