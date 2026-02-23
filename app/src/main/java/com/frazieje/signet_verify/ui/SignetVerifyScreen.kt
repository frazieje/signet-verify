package com.frazieje.signet_verify.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch

@Composable
fun SignetVerifyScreen(vm: SignetVerifyViewModel) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start
        ) {
            val requestState = vm.requestStateFlow.collectAsStateWithLifecycle(RequestState())
            val scope = rememberCoroutineScope()
            val paddingV = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            val urlText = rememberSaveable { mutableStateOf("") }
            Spacer(modifier = Modifier.padding(vertical = 20.dp))
            Text(
                text = "Enter / paste a URL",
                modifier = Modifier.padding(paddingV),
                style = MaterialTheme.typography.headlineSmall
            )
            TextField(
                value = urlText.value,
                modifier = Modifier.padding(paddingV),
                onValueChange = { urlText.value = it }
            )
            Button(
                modifier = Modifier.padding(paddingV),
                onClick = {
                    scope.launch {
                        vm.sendRequest(urlText.value)
                    }
                }
            ) {
                Text(text = "Send Request")
            }
            if (requestState.value.loading) {
                CircularProgressIndicator()
            } else {
                if (requestState.value.result != null) {
                    val result = requestState.value.result!!
                    if (result.successful) {
                        Text(
                            modifier = Modifier.padding(paddingV),
                            text = "Response from ${urlText.value}:"
                        )
                        Text(
                            modifier = Modifier.padding(start = 16.dp),
                            text = "Status: ${result.status}"
                        )
                        Text(
                            modifier = Modifier.padding(start = 16.dp),
                            text = "Length: ${result.length}"
                        )
                        Text(
                            modifier = Modifier.padding(start = 16.dp),
                            text = "Signed: ${if (result.signed) "Yes" else "No"}"
                        )
                        Text(
                            modifier = Modifier.padding(start = 16.dp),
                            text = "Verified: ${if (result.verified) "Yes" else "No"}"
                        )
                    } else {
                        Text(
                            modifier = Modifier.padding(paddingV),
                            text = "Request Failed"
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.padding(paddingV))
                }
            }
        }
    }
}