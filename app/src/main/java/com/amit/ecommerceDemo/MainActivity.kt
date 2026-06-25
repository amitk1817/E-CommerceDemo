package com.amit.ecommerceDemo

import com.amit.ecommerceDemo.screens.HomeScreen
import com.amit.ecommerceDemo.screens.ProductDetailsScreen
import com.amit.ecommerceDemo.theme.EcommerceTheme
import com.amit.ecommerceDemo.viewmodels.HomeViewModel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcommerceTheme {
                val navController = rememberNavController()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            topBar = { TopBar() }
                        ) { innerPadding ->
                            HomeScreen(
                                viewModel = viewModel,
                                modifier = Modifier.padding(innerPadding),
                                onProductClick = { product ->
                                    viewModel.selectProduct(product)
                                    navController.navigate("details")
                                }
                            )
                        }
                    }
                    composable("details") {
                        uiState.selectedProduct?.let { product ->
                            ProductDetailsScreen(
                                product = product,
                                onBack = { navController.popBackStack() }
                            )
                        } ?: run {
                            navController.popBackStack()
                        }
                    }
                }
            }
        }
    }

    @Composable
    fun TopBar() {
        Text(
            modifier = Modifier
                .padding(top = 49.dp, bottom = 16.dp)
                .fillMaxWidth(),
            text = stringResource(R.string.home_title),
            textAlign = TextAlign.Center,
            fontSize = 20.sp,
            fontWeight = FontWeight.Normal
        )
    }
}
