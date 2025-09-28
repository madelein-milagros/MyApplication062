package com.tecsup.myapplication06

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tecsup.myapplication06.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplication06Theme {
                AppNavGraph()
            }
        }
    }
}

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("profile") { ProfileScreen { navController.popBackStack() } }
        composable("screen1") { SimpleScreen("Pantalla 1", { navController.popBackStack() }, PastelGreen) }
        composable("screen2") { SimpleScreen("Pantalla 2", { navController.popBackStack() }, PastelBlue) }
        composable("screen3") { SimpleScreen("Pantalla 3", { navController.popBackStack() }, Color(0xFFFFCCBC)) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    var counter by rememberSaveable { mutableStateOf(0) }
    Scaffold(
        topBar = {
            CustomTopBar(
                onNavClick = { /* Drawer */ },
                onProfileClick = { navController.navigate("profile") }
            )
        },
        bottomBar = {
            CustomBottomBar { route -> navController.navigate(route) }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { counter++ }, containerColor = PastelPink) {
                Text("+", fontSize = 24.sp, color = Color.White)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PastelYellow)
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Has presionado el botón $counter veces", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF5D4037))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(onNavClick: () -> Unit, onProfileClick: () -> Unit) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = onNavClick) {
                Icon(Icons.Rounded.Menu, contentDescription = "Menu", tint = Color(0xFF81C784))
            }
        },
        title = { Text("Menus en Compose", color = Color(0xFF5D4037)) },
        actions = {
            IconButton(onClick = { }) {
                Icon(Icons.Rounded.Search, contentDescription = "Buscar", tint = Color(0xFF64B5F6))
            }
            IconButton(onClick = onProfileClick) {
                Icon(Icons.Outlined.AccountCircle, contentDescription = "Perfil", tint = Color(0xFFFFB74D))
            }
        }
    )
}

@Composable
fun CustomBottomBar(onNavigate: (String) -> Unit) {
    BottomAppBar(containerColor = PastelPurple) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconButton(onClick = { onNavigate("screen1") }) {
                Icon(Icons.Filled.Build, contentDescription = "Build", tint = Color(0xFF4DB6AC))
            }
            IconButton(onClick = { onNavigate("screen2") }) {
                Icon(Icons.Filled.Menu, contentDescription = "Menu", tint = Color(0xFFBA68C8))
            }
            IconButton(onClick = { onNavigate("screen3") }) {
                Icon(Icons.Filled.Favorite, contentDescription = "Favoritos", tint = Color(0xFFE57373))
            }
            IconButton(onClick = { onNavigate("home") }) {
                Icon(Icons.Filled.Home, contentDescription = "Home", tint = Color(0xFFFFB74D))
            }
        }
    }
}

@Composable
fun ProfileScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PastelBlue)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Perfil de usuario", style = MaterialTheme.typography.headlineLarge, color = Color(0xFF01579B))
        Spacer(modifier = Modifier.height(12.dp))
        Text("Nombre: Milagros Ramos", color = Color(0xFF0277BD))
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF81D4FA))) {
            Text("Volver")
        }
    }
}

@Composable
fun SimpleScreen(title: String, onBack: () -> Unit, bgColor: Color) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, style = MaterialTheme.typography.headlineLarge, color = Color(0xFF424242))
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = onBack) { Text("Volver") }
    }
}