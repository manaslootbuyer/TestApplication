package com.ed.testapplication.domain.usecase

import com.ed.testapplication.domain.repository.UsersRepository

class SearchUsersUseCase(private val repo: UsersRepository) {
    suspend operator fun invoke(name: String) = repo.search(name)
}

class GetUserUseCase(private val repo: UsersRepository) {
    suspend operator fun invoke(id: Long) = repo.get(id)
}