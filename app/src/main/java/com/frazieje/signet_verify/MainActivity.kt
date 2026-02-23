package com.frazieje.signet_verify

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.frazieje.signet_verify.network.SignetVerifyService
import com.frazieje.signet_verify.ui.SignetVerifyScreen
import com.frazieje.signet_verify.ui.SignetVerifyViewModel
import com.frazieje.signet_verify.ui.theme.SignetVerifyTheme
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import retrofit2.Retrofit

class MainActivity : ComponentActivity() {

    private val httpClient =
        OkHttpClient.Builder().build()
    private val service =
        Retrofit.Builder()
            .client(httpClient)
            .baseUrl("http://example.com")
            .build()
            .create(SignetVerifyService::class.java)

    private val viewModel = SignetVerifyViewModel(service)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SignetVerifyTheme {
                SignetVerifyScreen(viewModel)
            }
        }
    }

}