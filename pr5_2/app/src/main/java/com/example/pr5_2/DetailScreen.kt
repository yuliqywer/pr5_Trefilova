package com.example.pr5_2

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(productId: Int, navController: NavHostController) {
    val product = ProductRepository.products.find { it.id == productId }
    val context = LocalContext.current

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = { Text("О товаре") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (product != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(text = product.title, style = MaterialTheme.typography.headlineMedium)
                Text(text = product.description, style = MaterialTheme.typography.bodyLarge)

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                Text(text = "Категория: ${product.category}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Цена: ${product.price} руб.", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Вес/Объем: ${product.weight}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Срок годности: ${product.expirationDate}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Калорийность: ${product.calories} ккал", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Страна: ${product.country}", style = MaterialTheme.typography.bodyLarge)

                if (product.discount > 0) {
                    Text(text = "Скидка: ${product.discount}%", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.error)
                }

                Spacer(modifier = Modifier.weight(1f))

                // ПУНКТ 2: Кнопка звонка через Intent
                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL).apply {
                            data = Uri.parse("tel:+78005553535") // Номер службы поддержки
                        }
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Icon(imageVector = Icons.Default.Phone, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Позвонить в поддержку")
                }
            }
        } else {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Товар не найден")
            }
        }
    }
}