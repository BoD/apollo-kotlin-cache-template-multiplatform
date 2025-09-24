package com.example.apollokotlincache

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.apollographql.apollo.api.ApolloResponse
import com.example.apollokotlincache.graphql.UsersQuery
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App(
  response: ApolloResponse<UsersQuery.Data>?,
  onClick: () -> Unit = {},
) {
  MaterialTheme {
    Column(
      modifier = Modifier
        .fillMaxSize()
    ) {
      Button(onClick = onClick) {
        Text("Load")
      }
      Text(
        when {
          response == null -> {
            "Loading..."
          }

          response!!.data == null -> {
            "No data"
          }

          else -> {
            println("XXX UI notified")
            "Loaded, size=${response?.data?.users?.size}"
          }
        }
      )
    }
  }
}