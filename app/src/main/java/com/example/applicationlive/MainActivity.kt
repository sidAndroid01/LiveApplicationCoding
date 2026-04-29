package com.example.applicationlive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.applicationlive.data.model.Product
import com.example.applicationlive.ui.theme.ApplicationLiveTheme
import com.example.applicationlive.utils.UiState
import com.example.applicationlive.viewmodel.ProductsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ApplicationLiveTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    val vm: ProductsViewModel = viewModel()

                    val uiState by vm.uiState.collectAsStateWithLifecycle()

                    ProductsScreen(uiState, vm)
                }
            }
        }
    }
}

@Composable
fun ProductsScreen(uiState: UiState<List<Product>>, vm: ProductsViewModel) {
    when(uiState) {
        is UiState.Loading -> {
            CircularProgressIndicator()
        }
        is UiState.Error -> {
            // handle error here
        }
        is UiState.Success -> {
            val products = uiState.data
            Column {
                Button(onClick = { vm.sort() }) {
                    Text("Sort")
                }
                LazyColumn {
                    items(count = products.size, key = { idx -> products[idx].id }, itemContent = { idx ->
                        ProductItem(products[idx])
                    })
                }
            }
        }
    }
}

@Composable
fun ProductItem(prod: Product) {
    Row(modifier = Modifier.fillMaxWidth()) {
        AsyncImage(model = prod.thumbnail, contentDescription = prod.title)
        Column(modifier = Modifier.wrapContentSize()) {
            Text(text = prod.title.toString())
            Text(text = prod.discount.toString())
            Text(text = prod.price.toString())
        }
    }
}