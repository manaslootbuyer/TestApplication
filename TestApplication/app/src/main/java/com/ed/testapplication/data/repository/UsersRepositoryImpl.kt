package com.ed.testapplication.data.repository

import com.ed.testapplication.data.api.StackApi
import com.ed.testapplication.data.dto.toDomain
import com.ed.testapplication.domain.model.User
import com.ed.testapplication.domain.repository.UsersRepository

class UsersRepositoryImpl(
    private val api: StackApi
) : UsersRepository {

    override suspend fun search(name: String): List<User> =
        api.searchUsers(name)
            .items
            .map { it.toDomain() }

    override suspend fun get(id: Long): User =
        api.getUserById(id)
            .items
            .first()
            .toDomain()
}
