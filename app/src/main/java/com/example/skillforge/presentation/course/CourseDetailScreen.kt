package com.example.skillforge.presentation.course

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
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.skillforge.domain.model.Course
import com.example.skillforge.domain.model.Lesson
import com.example.skillforge.ui.theme.*

@Composable
fun CourseDetailScreen(
    courseId: String,
    viewModel: CourseDetailViewModel,
    onBackClick: () -> Unit,
    onLessonClick: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(courseId) {
        viewModel.loadCourse(courseId)
    }

    Scaffold(
        bottomBar = {
            uiState.course?.let { EnrollBottomBar(it) }
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = TealPrimary)
            }
        } else if (uiState.course != null) {
            val course = uiState.course!!
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = padding.calculateBottomPadding())
            ) {
                item { CourseHeader(course, onBackClick) }
                item {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            text = course.title,
                            style = Typography.headlineMedium,
                            color = TextPrimary
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Everything you need to start writing Kotlin",
                            style = Typography.bodyLarge,
                            color = TextSecondary
                        )
                        Spacer(Modifier.height(16.dp))
                        CourseStats(course)
                        Spacer(Modifier.height(24.dp))
                        InstructorCard(course.instructor)
                        Spacer(Modifier.height(24.dp))
                        Text(
                            text = course.description,
                            style = Typography.bodyMedium,
                            color = TextSecondary,
                            lineHeight = 22.sp
                        )
                        Spacer(Modifier.height(32.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            Text("Course content", style = Typography.titleLarge)
                            Text(
                                "${course.lessons.size} lessons - 41 min",
                                style = Typography.labelMedium,
                                color = TextSecondary
                            )
                        }
                        Spacer(Modifier.height(16.dp))
                    }
                }
                items(course.lessons) { lesson ->
                    LessonItem(lesson, onLessonClick)
                    Spacer(Modifier.height(12.dp))
                }
                item { Spacer(Modifier.height(20.dp)) }
            }
        }
    }
}

@Composable
fun CourseHeader(course: Course, onBackClick: () -> Unit) {
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(300.dp)) {
        AsyncImage(
            model = course.thumbnailUrl,
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(TealPrimary, TealDark)
                    )
                ),
            contentScale = ContentScale.Crop
        )
        
        // Gradient overlay for text readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.5f))
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.background(Color.White, CircleShape).size(40.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(20.dp))
                }
                IconButton(
                    onClick = {},
                    modifier = Modifier.background(Color.White, CircleShape).size(40.dp)
                ) {
                    Icon(Icons.Outlined.BookmarkBorder, contentDescription = "Bookmark", modifier = Modifier.size(20.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Surface(
                color = Color.White.copy(alpha = 0.2f),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = "// kotlin",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    color = Color.White,
                    style = Typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Text(
                text = course.title,
                style = Typography.headlineLarge,
                color = Color.White
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                course.categories.forEach { category ->
                    Surface(
                        color = Color.White.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = category,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            color = Color.White,
                            style = Typography.labelMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CourseStats(course: Course) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(16.dp))
            Text(" ${course.rating}", style = Typography.bodyMedium, fontWeight = FontWeight.Bold)
        }
        Text("${course.studentCount}", style = Typography.bodyMedium)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AccessTime, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(16.dp))
            Text(" ${course.duration}", style = Typography.bodyMedium, color = TextSecondary)
        }
        Text(
            text = course.level.name.lowercase().replaceFirstChar { it.uppercase() },
            style = Typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = TealPrimary
        )
    }
}

@Composable
fun InstructorCard(instructor: com.example.skillforge.domain.model.Instructor) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(TealPrimary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = instructor.name.split(" ").map { it.first() }.joinToString(""),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(instructor.name, style = Typography.titleMedium)
                Text(instructor.role, style = Typography.bodySmall, color = TextSecondary)
            }
            Text(
                text = "Follow",
                modifier = Modifier.clickable { },
                color = TealPrimary,
                fontWeight = FontWeight.Bold,
                style = Typography.bodyMedium
            )
        }
    }
}

@Composable
fun LessonItem(lesson: Lesson, onClick: (String) -> Unit) {
    Card(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
            .clickable { if (!lesson.isLocked) onClick(lesson.id) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (lesson.isLocked) IconBackground else TealLight),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (lesson.isLocked) Icons.Default.Lock else Icons.Default.PlayArrow,
                    contentDescription = null,
                    tint = if (lesson.isLocked) TextSecondary else TealPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(lesson.title, style = Typography.titleMedium)
                Text(lesson.duration, style = Typography.labelMedium, color = TextSecondary)
            }
            if (lesson.isFree) {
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

@Composable
fun EnrollBottomBar(course: Course) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 8.dp,
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .navigationBarsPadding(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("PRICE", style = Typography.labelSmall, color = TextSecondary)
                Text(
                    text = if (course.price == 0.0) "Free" else "$${course.price}",
                    style = Typography.headlineMedium,
                    color = TealPrimary,
                    fontWeight = FontWeight.Bold
                )
            }
            Button(
                onClick = {},
                modifier = Modifier
                    .height(56.dp)
                    .fillMaxWidth(0.7f),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
            ) {
                Text(
                    "Enroll now",
                    style = Typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
