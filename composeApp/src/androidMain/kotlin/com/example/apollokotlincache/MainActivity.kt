package com.example.apollokotlincache

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.tooling.preview.Preview
import com.apollographql.apollo.api.ApolloResponse
import com.example.apollokotlincache.graphql.UsersQuery
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    enableEdgeToEdge()
    super.onCreate(savedInstanceState)

    val api = Api(this)
    setContent {
      val response: ApolloResponse<UsersQuery.Data>? by api.modelsFromCache.collectAsState(null)
      val coroutineScope = rememberCoroutineScope()

      App(response, onClick = {
        coroutineScope.launch {
          api.load()
        }
      })
    }
  }
}

@Preview
@Composable
fun AppAndroidPreview() {
  App(null)
}