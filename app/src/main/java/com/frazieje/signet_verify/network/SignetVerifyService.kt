package com.frazieje.signet_verify.network

import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Url

interface SignetVerifyService {
    @GET
    suspend fun call(@Url url: String): Response<ResponseBody>
}