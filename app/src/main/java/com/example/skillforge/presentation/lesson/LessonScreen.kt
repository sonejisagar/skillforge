package com.example.skillforge.presentation.lesson

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.skillforge.domain.model.Lesson
import com.example.skillforge.ui.theme.*

/**
 * Lesson Screen displaying the video player and lesson content.
 * Closely matches the provided UI design.
 */
@Composable
fun LessonScreen(
    courseId: String,
    lessonId: String,
    viewModel: LessonViewModel,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    
    // Load lesson data when screen is entered
    LaunchedEffect(courseId, lessonId) {
        viewModel.loadLesson(courseId, lessonId)
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Lessons", "Notes", "Resources")

    Scaffold { padding ->
        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = TealPrimary)
            }
        } else if (uiState.currentLesson != null) {
            val currentLesson = uiState.currentLesson!!
            val lessons = uiState.course?.lessons ?: emptyList()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                // Video Player Section
                VideoPlayerArea(onBackClick)
                
                Column(modifier = Modifier.padding(20.dp)) {
                    // Lesson Metadata
                    Text(
                        text = "LESSON 1 - ${uiState.course?.title?.uppercase() ?: ""}",
                        style = Typography.labelMedium,
                        color = TealPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = currentLesson.title,
                        style = Typography.headlineMedium,
                        color = TextPrimary
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = currentLesson.description,
                        style = Typography.bodyMedium,
                        color = TextSecondary,
                        lineHeight = 22.sp
                    )
                    
                    Spacer(Modifier.height(24.dp))
                    
                    // Tabs Section
                    TabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = Color.Transparent,
                        contentColor = TealPrimary,
                        indicator = { tabPositions ->
                            if (selectedTab < tabPositions.size) {
                                val currentTabPosition = tabPositions[selectedTab]
                                // Compatible implementation of tabIndicatorOffset for high compatibility
                                val indicatorWidth by animateDpAsState(
                                    targetValue = currentTabPosition.width,
                                    label = "IndicatorWidth"
                                )
                                val indicatorOffset by animateDpAsState(
                                    targetValue = currentTabPosition.left,
                                    label = "IndicatorOffset"
                                )
                                
                                Box(
                                    Modifier
                                        .fillMaxWidth()
                                        .wrapContentSize(Alignment.BottomStart)
                                        .offset(x = indicatorOffset)
                                        .width(indicatorWidth)
                                ) {
                                    TabRowDefaults.SecondaryIndicator(
                                        color = TealPrimary
                                    )
                                }
                            }
                        },
                        divider = {}
                    ) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                text = {
                                    Text(
                                        text = title,
                                        style = if (selectedTab == index) Typography.titleMedium else Typography.bodyMedium,
                                        color = if (selectedTab == index) TextPrimary else TextSecondary
                                    )
                                }
                            )
                        }
                    }
                    
                    Spacer(Modifier.height(16.dp))
                    
                    // Tab Content (only Lessons implemented as per design)
                    if (selectedTab == 0) {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(lessons) { lesson ->
                                LessonRow(lesson, isPlaying = lesson.id == currentLesson.id)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VideoPlayerArea(onBackClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(Color(0xFF0F172A)) // Dark slate background
    ) {
        // Gradient overlay to match the teal theme in the player
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(TealPrimary.copy(alpha = 0.2f))
        )
        
        // Navigation and Action Buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.background(Color.White.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            
            IconButton(
                onClick = {},
                modifier = Modifier.background(Color.White.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(Icons.Default.Fullscreen, contentDescription = "Fullscreen", tint = Color.White)
            }
        }
        
        // Central Play Button
        Surface(
            modifier = Modifier
                .size(64.dp)
                .align(Alignment.Center),
            shape = CircleShape,
            color = Color.White
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Play",
                    tint = TealPrimary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        
        // Playback Progress Section
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("02:14", color = Color.White, fontSize = 12.sp)
                Text("06:00", color = Color.White, fontSize = 12.sp)
            }
            Slider(
                value = 0.4f,
                onValueChange = {},
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = TealPrimary,
                    inactiveTrackColor = Color.White.copy(alpha = 0.3f)
                )
            )
        }
    }
}

@Composable
fun LessonRow(lesson: Lesson, isPlaying: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isPlaying) TealLight.copy(alpha = 0.3f) else Color.White
        ),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = if (isPlaying) TealPrimary else CardBorder
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Lesson Status Icon
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        color = when {
                            lesson.isLocked -> IconBackground
                            isPlaying -> TealPrimary
                            else -> TealLight
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = when {
                        lesson.isLocked -> Icons.Default.Lock
                        isPlaying -> Icons.Default.Pause
                        else -> Icons.Default.PlayArrow
                    },
                    contentDescription = null,
                    tint = if (isPlaying) Color.White else if (lesson.isLocked) TextSecondary else TealPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
            
            Spacer(Modifier.width(16.dp))
            
            // Lesson Details
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = lesson.title,
                    style = Typography.titleMedium,
                    color = if (isPlaying) TealPrimary else TextPrimary
                )
                Text(
                    text = if (isPlaying) "Now playing - ${lesson.duration}" else lesson.duration,
                    style = Typography.labelMedium,
                    color = if (isPlaying) TealPrimary else TextSecondary
                )
            }
            
            // Free Badge
            if (lesson.isFree && !isPlaying) {
                Surface(
                    color = TealLight,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = "FREE",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = TealPrimary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
