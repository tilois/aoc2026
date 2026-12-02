import kyo.*

enum SearchForElements extends (Map[Int, Int] => List[Int]):
    case MostOften
    case LeastOften

    def apply(input: Map[Int, Int]) = this match
        case MostOften => input.toList.sortBy(-_._2).map(_._1)
        case LeastOften => input.toList.sortBy(_._2).map(_._1)
    

def readNumbers(path: Path) = Path.runReadOnly(
    for {
        chunks <- path.readLines
        lines <- chunks
    } yield lines.toInt
)

def findThree[S](chunks: Chunk[Int] < S, searchFor: SearchForElements) = for {
    numbers <- chunks
    counts = numbers.toSeq.groupMapReduce(identity)(_ => 1)(_ + _)
} yield searchFor(counts).take(3)

object Part1 extends KyoApp:
    run {
        for {
            numbers <- readNumbers(Path(args.head))
            tops <- findThree(numbers, SearchForElements.MostOften)
            result = tops.foldLeft(1)(_ * _)
            _ <- Console.printLine(s"${tops.mkString(" * ")} = $result")
        } yield ()
    }

object Part2 extends KyoApp:
    run {
        for {
            numbers <- readNumbers(Path(args.head))
            tops <- findThree(numbers, SearchForElements.LeastOften)
            result = tops.foldLeft(1)(_ * _)
            _ <- Console.printLine(s"${tops.mkString(" * ")} = $result")
        } yield ()
    }