package net.kingchev.avroraserver

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class AvroraServerApplication

fun main(args: Array<String>) {
	runApplication<AvroraServerApplication>(*args)
}
