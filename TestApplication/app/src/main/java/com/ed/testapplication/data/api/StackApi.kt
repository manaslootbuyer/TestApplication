package com.ed.testapplication.data.api

import com.ed.testapplication.data.dto.UsersResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface StackApi {

    @GET("2.3/users")
    suspend fun searchUsers(
        @Query("inname") name: String,
        @Query("pagesize") size: Int = 20,
        @Query("order") order: String = "asc",
        @Query("sort") sort: String = "name",
        @Query("site") site: String = "stackoverflow"
    ): UsersResponse

    @GET("2.3/users/{id}")
    suspend fun getUserById(
        @Path("id") id: Long,
        @Query("site") site: String = "stackoverflow"
    ): UsersResponse
}
