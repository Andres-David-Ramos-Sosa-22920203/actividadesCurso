package com.example.mycity.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mycity.ui.data.MyCityCategory
import com.example.mycity.ui.data.Recommendation

enum class CityScreen { Categories, Recommendations, Detail }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityApp(
    viewModel: CityViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = CityScreen.Categories.name
    ) {
        composable(route = CityScreen.Categories.name) {
            CategoryListScreen(
                categories = uiState.categories,
                onCategoryClick = {
                    viewModel.updateCategory(it)
                    navController.navigate(CityScreen.Recommendations.name)
                }
            )
        }
        composable(route = CityScreen.Recommendations.name) {
            RecommendationListScreen(
                recommendations = uiState.recommendations,
                onBack = { navController.popBackStack() },
                onRecommendationClick = {
                    viewModel.updateRecommendation(it)
                    navController.navigate(CityScreen.Detail.name)
                }
            )
        }
        composable(route = CityScreen.Detail.name) {
            uiState.currentRecommendation?.let { recommendation ->
                DetailScreen(
                    recommendation = recommendation,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListScreen(
    categories: List<MyCityCategory>,
    onCategoryClick: (MyCityCategory) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Oaxaca Guide") })
        }
    ) { pad ->
        LazyColumn(modifier = Modifier.padding(pad).fillMaxSize()) {
            items(categories) { cat ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable { onCategoryClick(cat) }
                ) {
                    Text(
                        text = cat.name,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationListScreen(
    recommendations: List<Recommendation>,
    onRecommendationClick: (Recommendation) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lugares") },
                navigationIcon = {
                    Button(onClick = onBack, modifier = Modifier.padding(horizontal = 8.dp)) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { pad ->
        LazyColumn(modifier = Modifier.padding(pad)) {
            items(recommendations) { rec ->
                ListItem(
                    headlineContent = { Text(rec.name) },
                    supportingContent = { Text(rec.address) },
                    modifier = Modifier.clickable { onRecommendationClick(rec) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(recommendation: Recommendation, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Información") },
                navigationIcon = {
                    Button(onClick = onBack, modifier = Modifier.padding(horizontal = 8.dp)) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { pad ->
        Column(modifier = Modifier.padding(pad).padding(16.dp)) {
            Text(recommendation.name, style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(8.dp))
            Text(recommendation.description, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(16.dp))
            Text("📍 ${recommendation.address}", style = MaterialTheme.typography.labelLarge)
        }
    }
}