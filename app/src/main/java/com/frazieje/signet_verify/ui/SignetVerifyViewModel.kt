package com.frazieje.signet_verify.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import com.frazieje.signet_verify.network.SignetVerifyService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import okhttp3.OkHttp
import okhttp3.OkHttpClient
import retrofit2.Retrofit

class SignetVerifyViewModel(private val service: SignetVerifyService) : ViewModel() {

    private val requestFlow = MutableStateFlow(RequestState())

    val requestStateFlow: Flow<RequestState> = requestFlow

    suspend fun sendRequest(url: String) {
        requestFlow.value = RequestState(true)
        if (url.isEmpty()) {
            requestFlow.value = RequestState(result = RequestResult())
            return
        }

        requestFlow.value = try {
            val resp = service.call(url)
            val plain = resp.headers()["Content-Length"]
            val appView = resp.raw().header("Content-Length")
            val netView = resp.raw().networkResponse?.header("Content-Length")
            RequestState(result = RequestResult(
                resp.isSuccessful,
                resp.code(),
                plain?.toLong() ?: appView?.toLong() ?: netView?.toLong() ?: -1,
                resp.headers()["signature"]?.let { true } ?: false,
                resp.headers()["signature"]?.let { true } ?: false
            ))
        } catch (e: Exception) {
            Log.d("Signet-Verify", "Request Failed", e)
            RequestState(result = RequestResult())
        }
    }
}