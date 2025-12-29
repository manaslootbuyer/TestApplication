package com.ed.testapplication.domain.model

data class User(
    val id: Long,
    val name: String,
    val reputation: Int,
    val avatar: String?,
    val location: String?,
    val createdAt: Long
)