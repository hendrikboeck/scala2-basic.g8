ThisBuild / scalaVersion := "$scala_version$"
ThisBuild / organization := "$organization$"

name    := "$name$"
version := "0.1.0"

// libraryDependencies ++= Seq()

// resolvers ++= Seq("Maven Central" at "https://repo1.maven.org/maven2/")

scalacOptions ++= Seq(
  "-deprecation",    // Warn about use of deprecated APIs
  "-feature",        // Warn about features that should be explicitly enabled
  "-unchecked",      // Enable additional warnings where generated code depends on assumptions
  "-explaintypes",   // Explain type errors in more detail
  "-Xlint",          // Enable recommended additional warnings
  "-Wdead-code",     // Warn when dead code is identified
  "-Wunused:imports" // Warn if imports are unused
)
