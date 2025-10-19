scalaVersion := "3.3.7"

Test / fork := true

libraryDependencies += "org.testcontainers" % "testcontainers-mysql" % "2.0.1" % Test
libraryDependencies += "org.scalatest" %% "scalatest-freespec" % "3.2.19" % Test
libraryDependencies += "org.slf4j" % "slf4j-simple" % "2.0.17" % Test
