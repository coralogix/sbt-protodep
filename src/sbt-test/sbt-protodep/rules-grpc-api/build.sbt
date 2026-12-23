import com.coralogix.sbtprotodep.backends.BackendType

logLevel := Level.Debug

Global / protodepUseHttps := true
enablePlugins(Protodep)

ThisBuild / scalaVersion := "2.13.12"

lazy val protodeps = Protodep.generateProject("grpc-deps", backend = BackendType.Protodep)

lazy val root = (project in file("."))
  .settings(
    scalacOptions ++= Seq("-verbose")
  )
  .dependsOn(protodeps)
