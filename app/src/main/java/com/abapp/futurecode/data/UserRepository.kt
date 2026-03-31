package com.abapp.futurecode.data

import android.content.Context
import android.util.Log
import com.abapp.futurecode.data.room.UserDao
import com.abapp.futurecode.data.room.UserEntity
import com.abapp.futurecode.data.remote.ApiService
import com.abapp.futurecode.data.remote.UserDto
import com.abapp.futurecode.network.NetworkHelper
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject



class UserRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val api: ApiService,
    private val dao: UserDao
) {


    //get user
    fun getUsers(query: String): Flow<List<UserEntity>> {
        //get user
        return if (query.isBlank()) dao.getUsers() else dao.searchUsers(query)
    }





    //refresh
    suspend fun refreshUsers(): Boolean {
        val isOnline = NetworkHelper.isConnected(context)
        if (!isOnline) return false

        //get list
        return try {
            val users = api.getUsers().users
            if (users.isEmpty()) {
                Log.e("TAG", "refreshUsers: API returned empty list")
            }
            dao.replaceAll(users.map { it.toEntity() })
            true
        } catch (e: Exception) {
            Log.e("TAG", "refreshUsers failed", e)
            false
        }

    }

}






//user dto to user entity
private fun UserDto.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        name = name.orEmpty(),
        username = username.orEmpty(),
        email = email.orEmpty(),
        mobile = mobile ?: 0L,
        age = age ?: 0,
        gender = gender.orEmpty(),
        city = city.orEmpty(),
        profileImage = profileImage.orEmpty(),
        bio = bio.orEmpty(),
        rating = rating ?: 0.0,
        followers = followers ?: 0,
        following = following ?: 0,
        isOnline = isOnline ?: false,
        isVerified = isVerified ?: false,
        isPremium = isPremium ?: false,
        status = status.orEmpty(),
        joinedDate = joinedDate.orEmpty()
    )
}
