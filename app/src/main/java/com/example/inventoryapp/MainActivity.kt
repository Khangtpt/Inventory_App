package com.example.inventoryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.inventoryapp.data.Item
import com.example.inventoryapp.ui.theme.InventoryAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InventoryAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    InventoryApp()
                }
            }
        }
    }
}

// --- BỘ ĐIỀU HƯỚNG CHÍNH ---
@Composable
fun InventoryApp(
    viewModel: InventoryViewModel = viewModel(factory = InventoryViewModel.Factory)
) {
    // NavController đóng vai trò như "tài xế" giúp chuyển màn hình
    val navController = rememberNavController()

    // NavHost là "bản đồ", định nghĩa các tuyến đường (route)
    NavHost(navController = navController, startDestination = "home") {
        composable(route = "home") {
            HomeScreen(
                viewModel = viewModel,
                navigateToItemEntry = { navController.navigate("add_item") }
            )
        }
        composable(route = "add_item") {
            AddItemScreen(
                viewModel = viewModel,
                navigateBack = { navController.popBackStack() }
            )
        }
    }
}

// --- MÀN HÌNH 1: DANH SÁCH (HOME SCREEN) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: InventoryViewModel,
    navigateToItemEntry: () -> Unit
) {
    val itemList by viewModel.itemList.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Inventory") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = navigateToItemEntry) {
                Icon(Icons.Filled.Add, contentDescription = "Add Item")
            }
        }
    ) { innerPadding ->

        if (itemList.isEmpty()) {
            // Hiển thị khi không có dữ liệu (giống ảnh 1)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Oops!\nNo items in the inventory.\nTap + to add.",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        } else {
            // Hiển thị danh sách (giống ảnh 3)
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(itemList) { item ->
                    ItemRow(item)
                }
            }
        }
    }
}

// --- MÀN HÌNH 2: THÊM SẢN PHẨM (ADD ITEM SCREEN) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemScreen(
    viewModel: InventoryViewModel,
    navigateBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Add Item") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Item Name*") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Item Price*") },
                leadingIcon = { Text("$") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = quantity,
                onValueChange = { quantity = it },
                label = { Text("Quantity in Stock*") },
                modifier = Modifier.fillMaxWidth()
            )

            Text(text = "*required fields", style = MaterialTheme.typography.bodySmall)

            Button(
                onClick = {
                    if (name.isNotBlank() && price.isNotBlank() && quantity.isNotBlank()) {
                        viewModel.saveItem(
                            name,
                            price.toDoubleOrNull() ?: 0.0,
                            quantity.toIntOrNull() ?: 0
                        )
                        navigateBack() // Lưu xong thì tự động quay về màn hình chính
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }
    }
}

// --- COMPONENT: HIỂN THỊ 1 DÒNG SẢN PHẨM ---
@Composable
fun ItemRow(item: Item) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = item.name, style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "${item.quantity} in stock", style = MaterialTheme.typography.bodyMedium)
            }
            Text(text = "$${item.price}", style = MaterialTheme.typography.titleMedium)
        }
    }
}