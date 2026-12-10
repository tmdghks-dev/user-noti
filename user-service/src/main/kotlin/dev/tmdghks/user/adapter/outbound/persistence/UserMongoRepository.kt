package dev.tmdghks.user.adapter.outbound.persistence

import org.springframework.data.mongodb.repository.MongoRepository

interface UserMongoRepository : MongoRepository<UserDocument, String>
