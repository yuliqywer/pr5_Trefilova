package com.example.pr5_1

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    navController: NavHostController,
    isDark: Boolean,
    onToggleTheme: () -> Unit
) {
    val specialties = listOf(
        Specialty(
            id = 1,
            title = "Программист",
            description = "Разработка ПО и мобильных приложений.",
            code = "09.02.07",
            duration = "3 года 10 месяцев",
            qualification = "Программист, разработчик веб и мультимедийных приложений",
            passingScore = 185,
            budgetPlaces = 50,
            educationForm = "Очная"
        ),
        Specialty(
            id = 2,
            title = "Сетевой администратор",
            description = "Обеспечение работы сетей и серверов.",
            code = "09.02.06",
            duration = "3 года 10 месяцев",
            qualification = "Сетевой и системный администратор",
            passingScore = 160,
            budgetPlaces = 25,
            educationForm = "Заочная"
        )
    )


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ИТ-специальности") },
                actions = {
                    IconButton(onClick = onToggleTheme) {
                        Icon(
                            imageVector = if (isDark) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Сменить тему"
                        )
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar(
                actions = {
                    Text(
                        text = "Тема: ${if (isDark) "Темная" else "Светлая"}",
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(specialties) { spec ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {
                            navController.navigate("detail/${spec.id}")
                        },
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = spec.title, style = MaterialTheme.typography.titleLarge)
                        Text(text = "Код: ${spec.code}", style = MaterialTheme.typography.bodyMedium)
                        Text(text = "Форма: ${spec.educationForm}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}