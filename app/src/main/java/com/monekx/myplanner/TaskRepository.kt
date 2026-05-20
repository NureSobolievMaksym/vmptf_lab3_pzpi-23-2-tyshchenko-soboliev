package com.monekx.myplanner
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*

// 1. Модель даних
data class Task(
    val id: Int = 0,
    val title: String,
    val description: String,
    val completed: Boolean = false
)

// 2. Опис API маршрутів
interface TaskApi {
    @GET("api/tasks")
    suspend fun getTasks(): List<Task>

    @POST("api/tasks")
    suspend fun createTask(@Body task: Task): Task

    @PUT("api/tasks/{id}")
    suspend fun updateTask(@Path("id") id: Int, @Body task: Task): Task

    @DELETE("api/tasks/{id}")
    suspend fun deleteTask(@Path("id") id: Int): Response<Unit>
}

// 3. Об'єкт для створення клієнта
object NetworkClient {
    // 10.0.2.2 — це спеціальний IP для зв'язку емулятора з localhost твого ПК
    private const val BASE_URL = "http://10.72.113.23:5000/"

    val api: TaskApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TaskApi::class.java)
    }
}