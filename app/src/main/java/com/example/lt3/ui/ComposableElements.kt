package com.example.lt3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import com.example.lt3.R
import com.example.lt3.domain.Diet
import com.example.lt3.domain.Gender
import com.example.lt3.domain.ShelterService

object ComposableElements {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun AddRecord (modifier: Modifier = Modifier) {
        val genderOptions = listOf(stringResource(R.string.gender_male),
            stringResource(R.string.gender_female)
        )

        var showDialog by remember { mutableStateOf(false) }

        var name by remember { mutableStateOf("") }
        var species by remember { mutableStateOf("") }
        var ageText by remember { mutableStateOf("") }
        var ageInt by remember { mutableStateOf<Int?>(null) }
        var genderSelectorExpanded by remember { mutableStateOf(false) }
        var selectedGenderOption by remember { mutableStateOf(genderOptions[0]) }
        Column(modifier = modifier) {
            Text(
                text = stringResource(R.string.addrecord_label),
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(16.dp))
                    .fillMaxWidth()
                    .padding(40.dp)
            )
            Column (
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = modifier.padding(6.dp)) {

                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = name,
                    onValueChange = { name = it },
                    singleLine = true,
                    label = { Text(stringResource(R.string.addrecord_name)) }
                )
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = species,
                    onValueChange = { species = it },
                    singleLine = true,
                    label = { Text(stringResource(R.string.addrecord_species)) }
                )
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = ageText,
                    onValueChange = {ageText = it
                        ageInt = ageText.toIntOrNull()},
                    singleLine = true,
                    label = { Text(stringResource(R.string.addrecord_age)) }
                )
                ExposedDropdownMenuBox(
                    expanded = genderSelectorExpanded,
                    onExpandedChange = { genderSelectorExpanded = !genderSelectorExpanded }
                ) {
                    TextField(
                        value = selectedGenderOption,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(stringResource(R.string.addrecord_gender)) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = genderSelectorExpanded) },
                        modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable, true)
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
                        ShelterService.AddRecord(
                            name,
                            species,
                            ageInt,
                            enumValueOf<Gender>(selectedGenderOption.uppercase()),
                            true,
                            Diet.OMNIVORE)
                        showDialog = true
                    },
                    modifier = modifier.align(Alignment.End)
                ) { Text(stringResource(R.string.addrecord_add),
                    fontSize = 18.sp) }
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Success!") },
                text = { Text("Animal $name added successfully.") },
                confirmButton = {
                    Button(onClick = { showDialog = false }) {
                        Text("OK")
                    }
                }
            )
        }
    }

    @Composable
    fun RemoveRecord (modifier: Modifier = Modifier) {
        val animalsList by ShelterService.repository.animals.collectAsState()

        val snackbarHostState = remember { SnackbarHostState() }
        Scaffold (
            snackbarHost = { SnackbarHost(snackbarHostState) }
        )
        { padding ->
            Column(modifier) {
                Text(
                    stringResource(R.string.removerecord_label),
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(16.dp))
                        .fillMaxWidth()
                        .padding(40.dp)
                )
                if (animalsList.isNotEmpty()) {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(items = animalsList, key = { it.first }) { animalPair ->
                            val (id, animal) = animalPair

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                elevation = CardDefaults.cardElevation(4.dp),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "${animal.name} (ID: $id)")
                                    IconButton(onClick = { ShelterService.RemoveRecord(id) }) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "Remove ${animal.name}"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                if (animalsList.isEmpty()) {
                    val message = stringResource(R.string.removerecords_on_empty)
                    LaunchedEffect(Unit) {
                        snackbarHostState.showSnackbar(message)
                    }
                }
            }
        }
    }

    @Composable
    fun ShowRecords(modifier: Modifier = Modifier) {
        val animalsList by ShelterService.repository.animals.collectAsState()

        Column (modifier) {
            Text(stringResource(R.string.showrecords_label),
                color = MaterialTheme.colorScheme.onSecondary,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.secondary, shape = RoundedCornerShape(16.dp))
                    .fillMaxWidth()
                    .padding(40.dp))
            LazyColumn (
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()) {
                items(items = animalsList, key = { it.first }) { animalPair ->
                    val (id, animal) = animalPair

                    Card(
                        modifier = Modifier
                            .fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(4.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "${animal.name} (Age: ${animal.age} ID: $id)")
                        }
                    }
                }
            }
        }
    }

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
    data class BottomNavItem(
        val label: String,
        val icon: ImageVector
    )
}