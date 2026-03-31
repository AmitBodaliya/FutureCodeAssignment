package com.abapp.futurecode.data.remote

import retrofit2.http.GET



interface ApiService {
    @GET("task/user.json")
    suspend fun getUsers(): UsersResponse
}
