package example

import org.scalatest.freespec.AnyFreeSpec
import org.testcontainers.utility.DockerImageName
import org.testcontainers.mysql.MySQLContainer

class Test extends AnyFreeSpec {

  val mysql = new MySQLContainer(
    DockerImageName.parse(s"mysql:9.4.0")
  )

  "test" in {
    mysql.start()
  }
}

