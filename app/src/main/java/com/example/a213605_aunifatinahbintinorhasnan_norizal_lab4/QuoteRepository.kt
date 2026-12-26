
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

class QuoteRepository {

    private val api = RetrofitClient.api

    suspend fun getRandomQuote(): Quote? {
        return try {
            val response = api.getRandomQuote()

            if (response.isSuccessful) {
                response.body()?.firstOrNull()
            } else {
                null
            }

        } catch (e: Exception) {
            null
        }
    }
}
