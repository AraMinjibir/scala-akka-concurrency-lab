
ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.6"

lazy val root = (project in file("."))
  .settings(
    name := "scala-akka-concurrency-lab",
    libraryDependencies ++= Seq(
      "com.typesafe.akka" %% "akka-actor" % "2.8.5",
      "com.typesafe.akka" %% "akka-testkit" % "2.8.5" % Test
    )
  )
