package space.wavedotserver

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class WavedotServerApplication

fun main(args: Array<String>) {
	runApplication<WavedotServerApplication>(*args)
}
