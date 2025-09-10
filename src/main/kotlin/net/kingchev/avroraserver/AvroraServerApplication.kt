package net.kingchev.dekaserver

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DekaServerApplication

fun main(args: Array<String>) {
	runApplication<DekaServerApplication>(*args)
}
