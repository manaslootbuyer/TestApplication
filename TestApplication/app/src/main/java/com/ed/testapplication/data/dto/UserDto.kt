package com.ed.testapplication.data.dto

data class UserDto(
    val user_id: Long,
    val display_name: String,
    val reputation: Int,
    val profile_image: String?,
    val location: String?,
    val creation_date: Long
)