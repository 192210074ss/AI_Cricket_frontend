package com.example.aisports.api

import retrofit2.Response
import retrofit2.http.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

data class UserRequest(
    val email: String,
    val name: String,
    val google_id: String? = null,
    val profile_image_url: String? = null,
    val phone: String? = null,
    val date_of_birth: String? = null,
    val role: String = "player"
)

data class UserResponse(
    val success: Boolean,
    val message: String,
    val data: UserData?
)

data class UserData(
    val id: Int,
    val email: String,
    val name: String,
    val phone: String?,
    val date_of_birth: String?,
    val role: String,
    val profile_image_url: String?,
    val is_active: Boolean,
    val created_at: String
)

interface ApiService {
    @POST("api/users.php")
    suspend fun createUser(@Body user: UserRequest): Response<UserResponse>
    
    @GET("api/users.php")
    suspend fun getUserByEmail(@Query("email") email: String): Response<UserResponse>
    
    @GET("api/users.php")
    suspend fun getUserById(@Query("id") id: Int): Response<UserResponse>
}

object ApiClient {
    // For emulator: use "http://10.0.2.2/aicricket/"
    // For real device: use your PC's IP address
    // Your PC IP: 10.130.152.178
    // Make sure your phone and PC are on the same WiFi network
    private const val BASE_URL = "http://10.130.152.178/aicricket/"
    
    val service: ApiService = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .client(
            OkHttpClient.Builder()
                .addInterceptor(HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                })
                .build()
        )
        .build()
        .create(ApiService::class.java)
}

