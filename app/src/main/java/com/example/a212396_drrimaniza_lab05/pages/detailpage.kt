package com.example.a212396_drrimaniza_lab05.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.a212396_drrimaniza_lab05.viewmodel.PlantViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailPage(
    plantId: Int?,
    viewModel: PlantViewModel,
    navController: NavHostController
) {

    val plants by viewModel.plants.collectAsState()

    val plant = remember(plantId, plants) {
        plantId?.let { id ->
            plants.find { it.id == id }
        }
    }

    var description by remember(plant) {
        mutableStateOf(plant?.description ?: "")
    }

    var isEditing by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = plant?.name ?: "Plant Detail",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->

        if (plant == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Plant not found")
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF6F6F6))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // 🌿 HEADER
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        text = plant.name,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = plant.scientificName,
                        fontSize = 16.sp,
                        color = Color.Gray,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

            // 🌿 INFO SECTION
            WikiSection("Plant Type", plant.plantType)
            WikiSection("Leaf Type", plant.leafType)
            WikiSection("Flower", plant.flowerType)
            WikiSection("Fruit", plant.fruitType)
            WikiSection("Habitat", plant.habitat)

            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

            Spacer(modifier = Modifier.height(12.dp))

            // 📝 DESCRIPTION SECTION
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(Modifier.padding(16.dp)) {

                    Text(
                        "Description",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    if (isEditing) {

                        OutlinedTextField(
                            value = description,
                            onValueChange = { description = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Write plant description...") }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row {

                            Button(onClick = {
                                viewModel.updateDescription(plant.id, description)
                                isEditing = false
                            }) {
                                Text("Save")
                            }

                            Spacer(Modifier.width(8.dp))

                            OutlinedButton(onClick = {
                                description = ""
                                viewModel.updateDescription(plant.id, "")
                                isEditing = false
                            }) {
                                Text("Delete")
                            }
                        }

                    } else {

                        Text(
                            text = if (description.isBlank())
                                "No description yet"
                            else description
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(onClick = { isEditing = true }) {
                            Text("✏️")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun WikiSection(title: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = title,
                fontSize = 13.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}