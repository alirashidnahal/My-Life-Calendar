package com.mylife.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mylife.app.R
import com.mylife.app.data.DisplayMode
import com.mylife.app.ui.theme.GridBorderColor
import com.mylife.app.ui.theme.LivedColor
import com.mylife.app.ui.theme.RemainingColor
import java.time.format.DateTimeFormatter
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onNavigateToSettings: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                    IconButton(onClick = { /* TODO: Share functionality */ }) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // User info section
            if (uiState.userData.birthDate != null) {
                UserInfoSection(uiState)
                Spacer(modifier = Modifier.height(16.dp))
            } else {
                // Show setup message if no birth date
                SetupMessage(onNavigateToSettings = onNavigateToSettings)
                return@Scaffold
            }
            
            // Life grid
            LifeGrid(
                totalUnits = uiState.totalUnits,
                livedUnits = uiState.livedUnits,
                displayMode = uiState.userData.displayMode
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Statistics
            StatisticsSection(uiState)
        }
    }
}

@Composable
fun UserInfoSection(uiState: MainUiState) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "سن شما: ${uiState.age}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "تاریخ تولد: ${uiState.userData.birthDate?.format(DateTimeFormatter.ofPattern("yyyy/MM/dd"))}",
                fontSize = 14.sp
            )
            Text(
                text = "طول عمر فرضی: ${uiState.userData.lifeExpectancy} سال",
                fontSize = 14.sp
            )
            Text(
                text = "نحوه نمایش: ${uiState.userData.displayMode.title}",
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun SetupMessage(onNavigateToSettings: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "برای شروع، لطفاً تنظیمات را تکمیل کنید",
                fontSize = 18.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onNavigateToSettings) {
                Text("تنظیمات")
            }
        }
    }
}

@Composable
fun LifeGrid(
    totalUnits: Int,
    livedUnits: Int,
    displayMode: DisplayMode
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "نمایش عمر شما بر اساس ${displayMode.title}",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(1.dp),
                verticalArrangement = Arrangement.spacedBy(1.dp),
                modifier = Modifier.height(200.dp)
            ) {
                itemsIndexed(List(totalUnits) { it }) { index, _ ->
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(
                                if (index < livedUnits) LivedColor else RemainingColor
                            )
                            .border(0.5.dp, GridBorderColor)
                    )
                }
            }
        }
    }
}

@Composable
fun StatisticsSection(uiState: MainUiState) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "آمار",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatItem(
                    title = stringResource(R.string.lived_time),
                    value = "${uiState.livedUnits} ${uiState.userData.displayMode.title}"
                )
                StatItem(
                    title = stringResource(R.string.remaining_time),
                    value = "${uiState.remainingUnits} ${uiState.userData.displayMode.title}"
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            LinearProgressIndicator(
                progress = uiState.livedPercentage,
                modifier = Modifier.fillMaxWidth(),
                color = LivedColor,
                trackColor = RemainingColor
            )
            
            Text(
                text = "${(uiState.livedPercentage * 100).toInt()}% از عمر سپری شده",
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun StatItem(title: String, value: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontSize = 12.sp,
            color = Color.Gray
        )
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
} 