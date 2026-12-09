package com.example.pr5_1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(specialtyId: Int, navController: NavHostController) {
    val specialty = when (specialtyId) {
        1 -> Specialty(
            id = 1,
            title = "Программист",
            description = "Разработка ПО и мобильных приложений.",
            code = "09.02.07",
            duration = "3 года 10 месяцев",
            qualification = "Программист, разработчик веб и мультимедийных приложений",
            passingScore = 185,
            budgetPlaces = 50,
            educationForm = "Очная"
        )
        2 -> Specialty(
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
        else -> null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали специальности") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (specialty != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(text = specialty.title, style = MaterialTheme.typography.headlineMedium)
                Text(text = "Специальность: ${specialty.code}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Срок обучения: ${specialty.duration}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Квалификация: ${specialty.qualification}", style = MaterialTheme.typography.bodyLarge)
                Text(text = specialty.description, style = MaterialTheme.typography.bodyMedium)

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                Text(text = "Форма обучения: ${specialty.educationForm}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Проходной балл: ${specialty.passingScore}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Бюджетные места: ${specialty.budgetPlaces}", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Специальность не найдена")
            }
        }
    }
}