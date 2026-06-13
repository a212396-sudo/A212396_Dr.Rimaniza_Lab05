package com.example.a212396_drrimaniza_lab05.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.AppTheme
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.a212396_drrimaniza_lab05.viewmodel.PlantViewModel
import com.example.a212396_drrimaniza_lab05.data.PlantEntity

// 1. Data Model Dinamik (Ditambah field 'type' untuk penapisan kategori)


@OptIn( ExperimentalMaterial3Api::class,
    ExperimentalLayoutApi::class)
@Composable
fun PlantPage(viewmodel: PlantViewModel,
              navController: NavHostController
) {

    val plants by viewmodel.plants.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var plantType by remember { mutableStateOf("") }
    var leafType by remember { mutableStateOf("") }
    var flowerType by remember { mutableStateOf("") }
    var fruitType by remember { mutableStateOf("") }
    var habitatType by remember { mutableStateOf("") }


    var showFilter by remember { mutableStateOf(false) }
    var applyFilter by remember { mutableStateOf(false) }
    var filterTrigger by remember { mutableStateOf(0) }


    val trigger = filterTrigger

    val filteredPlants = plants.filter { plant ->

        val matchesSearch =
            plant.name.contains(searchQuery, true) ||
                    plant.scientificName.contains(searchQuery, true)

        val matchesFilter =
            (plantType.isEmpty() || plant.plantType == plantType) &&
                    (leafType.isEmpty() || plant.leafType == leafType) &&
                    (flowerType.isEmpty() || plant.flowerType == flowerType) &&
                    (fruitType.isEmpty() || plant.fruitType == fruitType) &&
                    (habitatType.isEmpty() || plant.habitat == habitatType)

        matchesSearch && matchesFilter
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        // HEADER
        item {
            Text(
                text = "Plant Identification",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // SEARCH BAR
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search plants, species, or status...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                shape = RoundedCornerShape(20.dp)
            )
        }

        // FILTER BUTTON
        item {
            Card {
                TextButton(
                    onClick = { showFilter = !showFilter },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Filter Plant")
                }
            }
        }

        if (showFilter) {

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        // PLANT TYPE
                        Text(
                            text = "🌳 Plant Type",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        val plantOptions = listOf(
                            "Tree",
                            "Shrub",
                            "Herb",
                            "Palm",
                            "Climber",
                            "Fern"
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            plantOptions.forEach { option ->
                                FilterChip(
                                    selected = plantType == option,
                                    onClick = { plantType = option },
                                    label = { Text(option) }
                                )
                            }
                        }

                        HorizontalDivider()

                        // LEAF TYPE
                        Text(
                            text = "🍃 Leaf Type",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        val leafOptions = listOf(
                            "Simple",
                            "Compound",
                            "Needle",
                            "Heart",
                            "Oval",
                            "Narrow"
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            leafOptions.forEach { option ->
                                FilterChip(
                                    selected = leafType == option,
                                    onClick = { leafType = option },
                                    label = { Text(option) }
                                )
                            }
                        }

                        HorizontalDivider()

                        // FLOWER
                        Text(
                            text = "🌸 Flower",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        val flowerOptions = listOf(
                            "None",
                            "White",
                            "Yellow",
                            "Red",
                            "Purple",
                            "Pink"
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            flowerOptions.forEach { option ->
                                FilterChip(
                                    selected = flowerType == option,
                                    onClick = { flowerType = option },
                                    label = { Text(option) }
                                )
                            }
                        }

                        HorizontalDivider()

                        // FRUIT
                        Text(
                            text = "🍎 Fruit",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        val fruitOptions = listOf(
                            "None",
                            "Berry",
                            "Capsule",
                            "Pod",
                            "Nut",
                            "Fleshy"
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            fruitOptions.forEach { option ->
                                FilterChip(
                                    selected = fruitType == option,
                                    onClick = { fruitType = option },
                                    label = { Text(option) }
                                )
                            }
                        }

                        HorizontalDivider()

                        // HABITAT
                        Text(
                            text = "🏞 Habitat",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        val habitatOptions = listOf(
                            "Forest",
                            "Urban",
                            "Garden",
                            "River",
                            "Coastal",
                            "Wetland"
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            habitatOptions.forEach { option ->
                                FilterChip(
                                    selected = habitatType == option,
                                    onClick = { habitatType = option },
                                    label = { Text(option) }
                                )

                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                applyFilter = true
                                showFilter = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Apply Filter")
                        }


                        OutlinedButton(
                            onClick = {
                                applyFilter = false
                                searchQuery = ""
                                plantType = ""
                                leafType = ""
                                flowerType = ""
                                fruitType = ""
                                habitatType = ""
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Reset Filter")
                        }
                    }


                }
            }

        }
        if (filteredPlants.isEmpty()) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No plants found 😢",
                        fontSize = 16.sp,
                        color = Color.Gray
                    )
                }
            }
        } else {
            items(filteredPlants) { plant ->
                PlantItemCard(plant, navController)
            }
        }
    }
}

@Composable
fun PlantItemCard(plant: PlantEntity,
                  navController: NavHostController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .clickable {
                navController.navigate("plant_detail/${plant.id}")
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.LightGray)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = plant.name,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = plant.scientificName,
                    color = Color.Gray
                )

                Text(
                    text = plant.plantType,
                    color = Color(0xFF4CAF50)
                )
            }
        }
    }
}


