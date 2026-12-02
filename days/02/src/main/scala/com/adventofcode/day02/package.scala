package com.adventofcode

import kyo.*

package object day02:
    
    def endlesslyLoop(input: String): Stream[Char, Any] =
        Stream.unfold(0)(idx => Present((input.charAt(idx)), (idx + 1) % input.length()))

    def readFrom(path: Path): String < (Sync & Abort[FileSystemException]) = 
        Path.runReadOnly(path.readLines).map(_.head.toList.mkString)