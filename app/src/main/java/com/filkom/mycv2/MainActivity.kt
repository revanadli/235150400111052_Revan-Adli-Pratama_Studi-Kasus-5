package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.ui.theme.MyCV2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCV2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {
        composable("login") {
            LoginScreen(navController = navController, viewModel = authViewModel)
        }
        composable("register") {
            RegisterScreen(navController = navController, viewModel = authViewModel)
        }
        composable("detail/{nim}/{nama}/{email}/{alamat}") { backStackEntry ->
            val nim = backStackEntry.arguments?.getString("nim") ?: ""
            val nama = backStackEntry.arguments?.getString("nama") ?: ""
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val alamat = backStackEntry.arguments?.getString("alamat") ?: ""
            DetailScreen(
                navController = navController,
                nim = nim,
                nama = nama,
                email = email,
                alamat = alamat
            )
        }
    }
}

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Halaman Login", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = viewModel.nim,
            onValueChange = { viewModel.onNimChange(it) },
            label = { Text("NIM") }
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.nama,
            onValueChange = { viewModel.onNamaChange(it) },
            label = { Text("Nama") }
        )
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                navController.navigate("detail/${viewModel.nim}/${viewModel.nama}/-/-")
            },
            modifier = Modifier.width(280.dp)
        ) {
            Text("LOGIN")
        }
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { navController.navigate("register") },
            modifier = Modifier.width(280.dp)
        ) {
            Text("DAFTAR")
        }
    }
}

@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Halaman Daftar", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = viewModel.nim,
            onValueChange = { viewModel.onNimChange(it) },
            label = { Text("NIM") }
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = viewModel.nama,
            onValueChange = { viewModel.onNamaChange(it) },
            label = { Text("Nama") }
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = viewModel.email,
            onValueChange = { viewModel.onEmailChange(it) },
            label = { Text("Email") }
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = viewModel.alamat,
            onValueChange = { viewModel.onAlamatChange(it) },
            label = { Text("Alamat") }
        )
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                navController.navigate("detail/${viewModel.nim}/${viewModel.nama}/${viewModel.email}/${viewModel.alamat}")
            },
            modifier = Modifier.width(280.dp)
        ) {
            Text("SIMPAN")
        }
    }
}

@Composable
fun DetailScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    nim: String,
    nama: String,
    email: String,
    alamat: String
) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Halaman Detail", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))

        Text("Selamat datang, $nama!", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text("NIM: $nim")
        Spacer(modifier = Modifier.height(8.dp))

        if (email != "-") {
            Text("Email: $email")
            Spacer(modifier = Modifier.height(8.dp))
        }
        if (alamat != "-") {
            Text("Alamat: $alamat")
            Spacer(modifier = Modifier.height(8.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { navController.navigate("register") { popUpTo("login") } }) {
            Text("Kembali ke Halaman Daftar")
        }
    }
}