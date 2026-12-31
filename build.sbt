import uk.gov.hmrc.DefaultBuildSettings

ThisBuild / scalaVersion := "3.3.9"
ThisBuild / majorVersion := 0

lazy val microservice = Project("zone-health", file("."))
  .enablePlugins(play.sbt.PlayScala, SbtDistributablesPlugin)
  .settings(libraryDependencies ++= AppDependencies.compile ++ AppDependencies.test)
  .settings(dependencyOverrides ++= AppDependencies.overrides)
  .settings(excludeDependencies ++= AppDependencies.exclusions)
  .settings(scalacOptions += "-Wconf:src=routes/.*:s")

lazy val it = project.in(file("it"))
  .enablePlugins(play.sbt.PlayScala)
  .dependsOn(microservice % "test->test")
  .settings(DefaultBuildSettings.itSettings())
  .settings(dependencyOverrides ++= AppDependencies.overrides)
  .settings(excludeDependencies ++= AppDependencies.exclusions)
