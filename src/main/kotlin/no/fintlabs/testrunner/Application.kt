package no.fintlabs.testrunner

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class FintTestRunnerApplication

fun main(args: Array<String>) {
	runApplication<FintTestRunnerApplication>(*args)
}
