package dev.leanschavez.mediatracker

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MediatrackerApplication

fun main(args: Array<String>) {
	runApplication<MediatrackerApplication>(*args)
}
