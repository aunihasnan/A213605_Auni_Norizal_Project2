
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import retrofit2.Response
import retrofit2.http.GET

interface QuoteApiService {

    @GET("random")
    suspend fun getRandomQuote(): Response<List<Quote>>
}
