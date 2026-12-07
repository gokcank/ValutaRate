package com.gokcank.valutarate.presentation.screens.home

import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.gokcank.valutarate.domain.model.OfficialRate
import com.gokcank.valutarate.presentation.components.GlassCard
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip
import com.gokcank.valutarate.presentation.localization.LocalAppStrings
import com.gokcank.valutarate.domain.util.CurrencyUtils
import com.gokcank.valutarate.presentation.components.LineChart
import com.gokcank.valutarate.presentation.components.Sparkline
import androidx.compose.foundation.clickable
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import com.gokcank.valutarate.presentation.components.shimmerEffect
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val strings = LocalAppStrings.current
    val selectedHistory by viewModel.selectedCurrencyHistory.collectAsState()
    val allHistoricalRates by viewModel.allHistoricalRates.collectAsState()
    var selectedRate by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf<OfficialRate?>(null) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val haptic = LocalHapticFeedback.current

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text(strings.appName, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            androidx.compose.animation.AnimatedContent(
                targetState = uiState,
                label = "HomeScreenStateTransition"
            ) { targetState ->
                when (val state = targetState) {
                    is HomeUiState.Loading -> {
                        LazyColumn(
                            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp, top = 0.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            item {
                                ShimmerHeaderCard()
                            }
                            items(8) {
                                ShimmerRateCard()
                            }
                        }
                    }
                    is HomeUiState.Error -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(
                                text = strings.errorLoading + ": " + state.message,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                    is HomeUiState.Success -> {
                        LazyColumn(
                            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp, top = 0.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            item {
                                GlassCard(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Info, contentDescription = "Info", tint = MaterialTheme.colorScheme.onBackground)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            strings.tcmbRatesHeader
                                                .replace("{date}", state.tcmbDate)
                                                .replace("{time}", "15:30"),
                                            color = MaterialTheme.colorScheme.onBackground
                                        )
                                    }
                                }
                            }

                            val starredRates = state.officialRates.filter { rate ->
                                state.favoriteCurrencies.find { it.code == rate.code }?.isFavorite == true
                            }.sortedWith(
                                compareBy<com.gokcank.valutarate.domain.model.OfficialRate> { CurrencyUtils.getPopularityIndex(it.code) }
                                    .thenBy { it.code }
                            )

                            val nonStarredRates = state.officialRates.filter { rate ->
                                state.favoriteCurrencies.find { it.code == rate.code }?.isFavorite != true
                            }.sortedWith(
                                compareBy<com.gokcank.valutarate.domain.model.OfficialRate> { CurrencyUtils.getPopularityIndex(it.code) }
                                    .thenBy { it.code }
                            )

                            val sortedRates = starredRates + nonStarredRates

                            items(sortedRates) { rate ->
                                val isFav = state.favoriteCurrencies.find { it.code == rate.code }?.isFavorite == true
                                val histRates = allHistoricalRates[rate.code] ?: emptyList()
                                OfficialRateCard(
                                    rate = rate,
                                    isFavorite = isFav,
                                    historicalRates = histRates,
                                    showSparkline = true,
                                    onFavoriteToggle = { 
                                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                        viewModel.toggleFavorite(rate.code, !isFav) 
                                    },
                                    onClick = { 
                                        selectedRate = rate
                                        viewModel.selectCurrencyForHistory(rate.code)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
        
        if (selectedRate != null) {
            var selectedDays by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(7) }

            ModalBottomSheet(
                onDismissRequest = { 
                    selectedRate = null
                    viewModel.clearSelectedCurrency()
                },
                sheetState = sheetState,
                containerColor = Color.Transparent,
                dragHandle = null
            ) {
                val sheetContainerColor = if (com.gokcank.valutarate.ui.theme.LocalIsDarkTheme.current) {
                    Color(0xFF1A1F2E).copy(alpha = 0.94f)
                } else {
                    Color(0xFFF6F8FC).copy(alpha = 0.94f)
                }

                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(24.dp),
                    containerColor = sheetContainerColor
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Drag Handle custom
                        Box(
                            modifier = Modifier
                                .width(40.dp)
                                .height(4.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f))
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "${CurrencyUtils.getCurrencyFlag(selectedRate!!.code)} ${selectedRate!!.code} (${CurrencyUtils.getCurrencySymbol(selectedRate!!.code)})",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = CurrencyUtils.getCurrencyName(selectedRate!!.code, LocalAppStrings.current.languageCode),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        // 7 Gün / 15 Gün Filter Tabs
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f))
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf(7, 15).forEach { days ->
                                val isSelected = selectedDays == days
                                val tabBackground = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent
                                val tabTextColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)

                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(tabBackground)
                                        .clickable { 
                                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            selectedDays = days 
                                        }
                                        .padding(horizontal = 16.dp, vertical = 6.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = strings.chartDays.replace("{days}", days.toString()),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = tabTextColor
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        
                        val historyList = selectedHistory ?: emptyList()
                        val chartData = historyList.takeLast(selectedDays)
                        LineChart(
                            data = chartData,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp)
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun OfficialRateCard(
    rate: OfficialRate,
    isFavorite: Boolean,
    historicalRates: List<com.gokcank.valutarate.data.local.entity.HistoricalRateEntity> = emptyList(),
    showSparkline: Boolean = true,
    onFavoriteToggle: () -> Unit,
    onClick: () -> Unit
) {
    GlassCard(modifier = Modifier.fillMaxWidth().clickable { onClick() }) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = 4.dp)) {
                Text(
                    text = "${CurrencyUtils.getCurrencyFlag(rate.code)} ${rate.code} (${CurrencyUtils.getCurrencySymbol(rate.code)})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = CurrencyUtils.getCurrencyName(rate.code, LocalAppStrings.current.languageCode),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    modifier = Modifier.basicMarquee()
                )
            }

            // Optional Sparkline Mini Trend Chart
            if (showSparkline && historicalRates.size >= 2) {
                Sparkline(
                    rates = historicalRates,
                    modifier = Modifier.padding(horizontal = 6.dp)
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(horizontalAlignment = Alignment.End) {
                    val strings = LocalAppStrings.current
                    Text(
                        text = "${strings.buying}: ₺${rate.forexBuying ?: "-"}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${strings.selling}: ₺${rate.forexSelling ?: "-"}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                IconButton(onClick = onFavoriteToggle) {
                    Icon(
                        imageVector = if (isFavorite) androidx.compose.material.icons.Icons.Default.Star else androidx.compose.material.icons.Icons.Default.StarBorder,
                        contentDescription = "Toggle Favorite",
                        tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                    )
                }
            }
        }
    }
}

@Composable
fun ShimmerHeaderCard() {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .shimmerEffect()
            )
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .width(200.dp)
                    .height(20.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .shimmerEffect()
            )
        }
    }
}

@Composable
fun ShimmerRateCard() {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Box(
                    modifier = Modifier
                        .width(120.dp)
                        .height(24.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .shimmerEffect()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .width(180.dp)
                        .height(16.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .shimmerEffect()
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(horizontalAlignment = Alignment.End) {
                    Box(
                        modifier = Modifier
                            .width(80.dp)
                            .height(18.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .shimmerEffect()
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .width(80.dp)
                            .height(18.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .shimmerEffect()
                    )
                }
                Spacer(modifier = Modifier.width(48.dp)) // space for star button
            }
        }
    }
}

