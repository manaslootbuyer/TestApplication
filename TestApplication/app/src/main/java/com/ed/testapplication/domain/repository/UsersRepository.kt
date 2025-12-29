package com.ed.testapplication.domain.repository

import com.ed.testapplication.domain.model.User

interface UsersRepository {
    suspend fun search(name: String): List<User>
    suspend fun get(id: Long): User
}