import play.sbt.PlayImport
import sbt.*

object AppDependencies {

  val hmrcBootstrapVersion = "10.10.0"
  val hmrcMongoVersion     = "2.15.0"
  val mockitoVersion       = "2.2.3"
  val flexmarkVersion      = "0.64.8"

  // Security fixes for transitive dependencies. Remove once upstream libraries catch up.
  val overrides = Seq(
    "com.rabbitmq" %  "amqp-client" % "5.39.0",
    "org.jsoup"    %  "jsoup"       % "1.23.2",
    "io.opentelemetry" % "opentelemetry-api" % "1.67.0"
  )

  // Test libraries pulled in by bootstrap-test / play-test that this service does not use.
  val exclusions = Seq(
    ExclusionRule("com.github.tomakehurst", "wiremock"),
    ExclusionRule("io.appium"),
    ExclusionRule("net.sourceforge.htmlunit"),
    ExclusionRule("org.apache.maven", "maven-model")
  )

  val compile = Seq(
    "uk.gov.hmrc"       %% "bootstrap-backend-play-30" % hmrcBootstrapVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"        % hmrcMongoVersion,
    PlayImport.ws
  )

  val test = Seq(
    "uk.gov.hmrc"            %% "bootstrap-test-play-30"   % hmrcBootstrapVersion % Test,
    "com.vladsch.flexmark"   %  "flexmark-all"             % flexmarkVersion      % Test
  )

  val itTest = Seq(
    "uk.gov.hmrc"            %% "bootstrap-test-play-30"   % hmrcBootstrapVersion % "it",
    "uk.gov.hmrc.mongo"      %% "hmrc-mongo-test-play-30"  % hmrcMongoVersion     % "it",
    "com.vladsch.flexmark"   %  "flexmark-all"             % flexmarkVersion      % "it",
    "org.mockito"            %% "mockito-scala-scalatest"  % mockitoVersion       % "it",
    "com.dimafeng"           %% "testcontainers-scala"     % "0.44.1"             % "it"
  )
}
