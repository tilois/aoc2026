import Dependencies._

ThisBuild / scalaVersion     := "3.10.1"
ThisBuild / version          := "0.1.0-SNAPSHOT"
ThisBuild / organization     := "com.example"
ThisBuild / organizationName := "advent-of-code"

scalacOptions ++= Seq(
    "-Wvalue-discard",
    "-Wnonunit-statement",
    "-Wconf:msg=(unused.*value|discarded.*value|pure.*statement):error",
    "-language:strictEquality"
)

lazy val root = (project in file("."))
  .settings(
    name := "Advent of Code 2026"
  )

lazy val day01 = dayProject( 1, "Dusty Shed")
lazy val day02 = dayProject( 2, "Fulminating Farmland")

def dayProject(day: Int, title: String = ""): Project = Project.apply(f"day_$day%02d", file(f"days/$day%02d"))
  .settings(
    name := f"AoC Day $day%2d" + (if (title.nonEmpty) s" - $title" else ""),
    version := "0.1.0",
    libraryDependencies ++= Seq(
      kyoCore,
      kyoSystem,
      munit % Test,
    )
  ).enablePlugins(SbtKyoTestPlugin)

// See https://www.scala-sbt.org/1.x/docs/Using-Sonatype.html for instructions on how to publish to Sonatype.
