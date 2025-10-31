package com.example.lt3.domain


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Info
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

object ShelterService {
    var repository = DynamicAnimalRepository()
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun addRecord (modifier: Modifier = Modifier) {
        val genderOptions = listOf("MALE", "FEMALE")

        var name by remember { mutableStateOf("") }
        var species by remember { mutableStateOf("") }
        var ageText by remember { mutableStateOf("") }
        var genderSelectorExpanded by remember { mutableStateOf(false) }
        var selectedGenderOption by remember { mutableStateOf(genderOptions[0]) }

        Column (modifier) {
            Text(text = "Add record", fontSize = 24.sp)
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = name,
                onValueChange = { name = it},
                singleLine = true,
                label = { Text("Name") }
            )
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = species,
                onValueChange = { species = it},
                singleLine = true,
                label = { Text("Species") }
            )
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = ageText,
                onValueChange = { ageText = it },
                singleLine = true,
                label = { Text("Age") }
            )
            ExposedDropdownMenuBox(
                expanded = genderSelectorExpanded,
                onExpandedChange = { genderSelectorExpanded = !genderSelectorExpanded }
            ) {
                TextField(
                    value = selectedGenderOption,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Gender") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = genderSelectorExpanded) },
                    modifier = Modifier.menuAnchor()
                )

                ExposedDropdownMenu(
                    expanded = genderSelectorExpanded,
                    onDismissRequest = { genderSelectorExpanded = false }
                ) {
                    genderOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                selectedGenderOption = option
                                genderSelectorExpanded = false
                            }
                        )
                    }
                }
            }
            Button(
                onClick = {
                    repository.add(
                        Animal(
                            name,
                            species,
                            ageText.toIntOrNull(),
                            enumValueOf<Gender>(selectedGenderOption),
                            true,
                            Diet.OMNIVORE))
                }
            ) { Text("Add") }
        }
    }

    @Composable
    fun removeRecord (modifier: Modifier = Modifier) {
        val animalsList by repository.animals.collectAsState()
        Column (modifier) {
            Text("Remove record", fontSize = 24.sp)
            animalsList.forEach { animal ->
                Button(onClick = { repository.remove(animal.first) }) {
                    Text(text = "Remove ${animal.second.name}")
                }
            }
        }
    }

    @Composable
    fun showRecords(modifier: Modifier = Modifier) {
        Column (modifier) {
            Text("Saved records:", fontSize = 24.sp)
            for ((id, animal) in repository.animalMap) {
                Text("ID ${id}: ${animal.name} (${animal.age}, ${animal.gender})")
            }
        }

    }

    data class BottomNavItem(
        val label: String,
        val icon: ImageVector
    )

    @Composable
    fun BottomNavigationBar(
        items: List<BottomNavItem>,
        selectedIndex: Int,
        onItemSelected: (Int) -> Unit,
        modifier: Modifier = Modifier
    ) {
        NavigationBar(
            modifier = modifier,
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 3.dp
        ) {
            items.forEachIndexed { index, item ->
                NavigationBarItem(
                    selected = selectedIndex == index,
                    onClick = { onItemSelected(index) },
                    icon = {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label
                        )
                    },
                    label = {
                        Text(
                            text = item.label,
                            fontSize = 12.sp,
                            fontWeight = if (selectedIndex == index) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        indicatorColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun appPreview() {
    var selectedTab by remember { mutableStateOf(0) }

    val navItems = listOf(
        ShelterService.BottomNavItem("View", Icons.Default.Info),
        ShelterService.BottomNavItem("Add", Icons.Default.Add),
        ShelterService.BottomNavItem("Remove", Icons.Default.Clear)
    )
    Scaffold(
        bottomBar = {
            ShelterService.BottomNavigationBar(
                items = navItems,
                selectedIndex = selectedTab,
                onItemSelected = { selectedTab = it }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).navigationBarsPadding()) {
            ShelterService.addRecord()
        }
    }
}