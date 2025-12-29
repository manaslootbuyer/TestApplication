package com.ed.testapplication.domain.usecase

import com.ed.testapplication.domain.model.User
import com.ed.testapplication.domain.repository.UsersRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchUsersUseCaseTest {

    private val repo = mockk<UsersRepository>()
    private val useCase = SearchUsersUseCase(repo)

    @Test
    fun `returns users from repository`() = runTest {
        val users = listOf(
            User(1, "Alice", 100, null, null, 0)
        )

        coEvery { repo.search("Alice") } returns users

        val result = useCase("Alice")

        assertEquals(users, result)
    }

    @Test
    fun `returns empty list when repository returns empty`() = runTest {
        coEvery { repo.search("Bob") } returns emptyList()

        val result = useCase("Bob")

        assertTrue(result.isEmpty())
    }
}
