lazy val root = project
  .in(file("."))
  .settings(
    addSbtPlugin("com.github.sbt" % "sbt-git" % "2.2.0"),
    addSbtPlugin("com.thesamet" % "sbt-protoc" % "1.0.8"),
    addSbtPlugin("com.eed3si9n" % "sbt-assembly" % "2.5.0"),
    addSbtPlugin("com.github.sbt" % "sbt-ci-release" % "1.12.1"),
    addSbtPlugin("org.scalameta" % "sbt-scalafmt" % "2.6.2"),
    addSbtPlugin("com.github.sbt" % "sbt-ghpages" % "0.10.0"),
    addSbtPlugin("org.scalameta" % "sbt-mdoc" % "2.10.0"),
    addSbtPlugin("com.eed3si9n" % "sbt-buildinfo" % "0.14.0"),
    // // Let's add our sbt plugin to the sbt too ;)
    // unmanagedSourceDirectories in Compile ++= {
    //   val pluginMainDir = baseDirectory.value.getParentFile / "sbt-plugin" / "src" / "main"
    //   List(pluginMainDir / "scala", pluginMainDir / s"scala-sbt-${Keys.sbtBinaryVersion.value}")
    // },
    libraryDependencies += "com.thesamet.scalapb" %% "compilerplugin" % "0.11.17"
  )
