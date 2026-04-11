package com.form.restapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.form.restapi.screens.ProductCard
import com.form.restapi.screens.ProductDetailScreen
import com.form.restapi.ui.theme.RestApiTheme
import com.form.restapi.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RestApiTheme {
                MyRestApiApplication()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyRestApiApplication() {

    val navController = rememberNavController()
    val productViewModel: ProductViewModel = viewModel()

    val products = productViewModel.products.collectAsState()
    val isLoading = productViewModel.isLoading.collectAsState()

    LaunchedEffect(Unit) {
        productViewModel.loadProducts()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Products") }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "list",
            modifier = Modifier.padding(innerPadding)
        ) {

            // 📦 LISTA DE PRODUTOS
            composable("list") {

                if (isLoading.value) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        items(products.value) { product ->
                            ProductCard(
                                product = product,
                                onClick = {
                                    navController.navigate("detail/${product.id}")
                                }
                            )
                        }
                    }
                }
            }

            // 🔍 DETALHES
            composable("detail/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toInt()

                val product = products.value.find { it.id == id }

                product?.let {
                    ProductDetailScreen(it)
                }
            }
        }
    }
}