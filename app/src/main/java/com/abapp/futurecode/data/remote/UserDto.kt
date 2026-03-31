package com.abapp.futurecode.data.remote



//response
data class UsersResponse(
    val users: List<UserDto>
)


//user data
data class UserDto(
    val id: Int,
    val name: String? = null,
    val username: String? = null,
    val email: String? = null,
    val mobile: Long? = null,
    val age: Int? = null,
    val gender: String? = null,
    val city: String? = null,
    val profileImage: String? = null,
    val bio: String? = null,
    val rating: Double? = null,
    val followers: Int? = null,
    val following: Int? = null,
    val isOnline: Boolean? = null,
    val isVerified: Boolean? = null,
    val isPremium: Boolean? = null,
    val status: String? = null,
    val joinedDate: String? = null
)
