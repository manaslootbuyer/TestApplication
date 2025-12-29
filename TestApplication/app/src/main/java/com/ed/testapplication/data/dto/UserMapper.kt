package com.ed.testapplication.data.dto

import com.ed.testapplication.domain.model.User

fun UserDto.toDomain() = User(
    id = user_id,
    name = display_name,
    reputation = reputation,
    avatar = profile_image,
    location = location,
    createdAt = creation_date
)