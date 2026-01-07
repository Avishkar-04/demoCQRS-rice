package com.prnl.democqrsrice.config

import org.springframework.context.annotation.Configuration
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories

@Configuration
@EnableMongoRepositories(basePackages = ["com.prnl.democqrsrice.repository"])
class MongoConfig
