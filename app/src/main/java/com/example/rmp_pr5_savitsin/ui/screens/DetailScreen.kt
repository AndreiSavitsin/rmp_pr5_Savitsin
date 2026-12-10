package com.example.rmp_pr5_savitsin.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.rmp_pr5_savitsin.data.SpecialityRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(productId: Int, navController: NavHostController) {
    val context = LocalContext.current
    val speciality = SpecialityRepository.getById(productId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Информация о товаре") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (speciality == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Товар не найден")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = speciality.name,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Описание: ${speciality.description}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Код: ${speciality.code}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Срок обучение: ${speciality.term}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Квалификация: ${speciality.qualification}",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "специальности")
@Composable
fun DetailScreenPreview() {
    MaterialTheme {
        DetailScreen(productId = 1, navController = rememberNavController())
    }
}