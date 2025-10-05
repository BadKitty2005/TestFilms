package com.example.testfilms.data
import com.example.testfilms.data.Film
import com.example.testfilms.data.FlmsApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FilmRepository(private val api: FlmsApi) {
    suspend fun FetchFilms(): Result<List<Film>> = withContext(Dispatchers.IO) {
        try {
            val resp = api.getFilms()
            val list = resp.films ?: emptyList()
            Result.success(list)
        } catch (t: Throwable) {
            Result.failure(t)
        }
    }
}