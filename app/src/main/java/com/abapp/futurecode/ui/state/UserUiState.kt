package com.abapp.futurecode.ui.state

import com.abapp.futurecode.data.room.UserEntity



data class UserUiState(
    val users: List<UserEntity> = emptyList(),
    val isLoading: Boolean = false,
    val isOffline: Boolean = false,
    val errorMessage: String? = null,
    val query: String = ""
)