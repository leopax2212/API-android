package com.form.restapi.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.form.restapi.model.Product

@Composable
fun ProductDetailScreen(product: Product) {
    Column(modifier = Modifier.padding(16.dp)) {

        AsyncImage(
            model = product.thumbnail,
            contentDescription = product.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )

        Spacer(Modifier.height(12.dp))

        Text(product.title, style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(8.dp))

        Text(product.description)

        Spacer(Modifier.height(8.dp))

        Text("R$ ${product.price}", style = MaterialTheme.typography.titleMedium)
    }
}