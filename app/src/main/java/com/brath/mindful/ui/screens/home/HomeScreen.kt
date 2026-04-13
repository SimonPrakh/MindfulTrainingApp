package com.brath.mindful.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.brath.mindful.ui.components.AccordionSection
import com.brath.mindful.ui.components.GradientButton
import com.brath.mindful.ui.components.SegmentedControl

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    var selectedMode by remember { mutableStateOf(1) } // 1 for Свободное упражнение

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quick Start", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { /*TODO*/ }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "More", tint = MaterialTheme.colorScheme.primary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.9f)
                )
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                
                SegmentedControl(
                    options = listOf("Готовая тренировка", "Свободное упражнение"),
                    selectedIndex = selectedMode,
                    onOptionSelected = { selectedMode = it }
                )

                // Central Duration
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "02:00",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 80.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-2).sp
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "TOTAL SESSION DURATION",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }

                AccordionSection(title = "Timings", icon = Icons.Default.List) {
                    TimingsContent()
                }

                AccordionSection(title = "Breathing", icon = Icons.Default.List) {
                    BreathingContent()
                }

                AccordionSection(title = "Audio & Metronome", icon = Icons.Default.List, defaultExpanded = false) {
                    AudioMetronomeContent()
                }

                AccordionSection(title = "Psychological Timer", icon = Icons.Default.List, defaultExpanded = false) {
                    PsychologicalTimerContent()
                }

                Spacer(modifier = Modifier.height(100.dp)) // Padding for CTA
            }

            // Bottom CTA BAR
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background.copy(alpha = 0.9f))
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                GradientButton(
                    text = "START SESSION",
                    icon = Icons.Default.PlayArrow,
                    onClick = { /*TODO*/ },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
