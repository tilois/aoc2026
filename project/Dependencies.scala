import sbt._

object Dependencies {
  private val kyoVersion = "1.0.0-RC7"

  lazy val munit = "org.scalameta" %% "munit" % "1.3.6"
  lazy val kyoCore = "io.getkyo" %% "kyo-core" % kyoVersion
  lazy val kyoSystem = "io.getkyo" %% "kyo-system" % kyoVersion
}
