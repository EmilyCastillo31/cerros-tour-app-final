package com.example.cerros_tour_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.cerros_tour_app.data.local.TourDatabase
import com.example.cerros_tour_app.data.repository.TourRepository
import com.example.cerros_tour_app.ui.components.TourCard
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cerros_tour_app.data.Tour

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onTourClick: (Int) -> Unit,
    onProfileClick: () -> Unit = {}
) {

    val context = LocalContext.current

    val repository = remember {
        TourRepository(
            TourDatabase.getDatabase(context).tourDao()
        )
    } //Acceso a la bd local

    val tours by repository.tours.collectAsStateWithLifecycle(
        initialValue = emptyList<Tour>()
    )   //Esta línea observa los destinos que emite Room y los convierte en un estado que Compose puede mostrar.
    LaunchedEffect(tours) {
        println("TOURS CARGADOS: ${tours.size}")
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Cerros Tour 🌿")
                },
                actions = {
                    TextButton(onClick = onProfileClick) {
                        Text("Mi perfil")
                    }
                }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Text(
                    text = "Descubre nuestros destinos",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Explora los mejores recorridos y miradores.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            items(tours) { tour ->

                TourCard(
                    tour = tour,
                    onClick = {
                        onTourClick(tour.id)
                    }
                )
            }
        }
    }
}