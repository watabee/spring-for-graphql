package com.github.watabee.springforgraphql

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpringForGraphqlApplication

fun main(args: Array<String>) {
	runApplication<SpringForGraphqlApplication>(*args)
}
