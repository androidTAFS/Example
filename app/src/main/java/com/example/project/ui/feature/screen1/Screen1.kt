package com.example.project.ui.feature.screen1

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.ui.component.FactItem
import com.example.project.ui.theme.ExampleTheme
import com.example.project.ui.theme.KidsBackground
import com.example.project.ui.theme.KidsPrimary
import com.example.project.ui.theme.KidsSecondary
import com.example.project.ui.theme.KidsSurface

@Composable
fun Screen1(
    count: Int,
    level: String,
    onIncrement: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize().background(KidsBackground)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(modifier = Modifier.size(60.dp), shape = CircleShape, color = KidsSecondary) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = KidsPrimary, modifier = Modifier.padding(12.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("С возвращением,", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                    Text("Любитель цветов", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = KidsPrimary,
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Ваш статус: $level", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Соберите 50 баллов, чтобы получить тюльпан бесплатно!", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(text = "$count Баллов", style = MaterialTheme.typography.headlineLarge, color = Color.White, fontWeight = FontWeight.Black)

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onIncrement,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Полить сад (+1)", color = KidsPrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Последние достижения", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            repeat(3) { index ->
                Row(
                    modifier = Modifier.padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(modifier = Modifier.size(48.dp), shape = RoundedCornerShape(12.dp), color = KidsSurface) {
                        Icon(Icons.Default.Stars, contentDescription = null, tint = KidsPrimary, modifier = Modifier.padding(12.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Медаль #${index + 1}", fontWeight = FontWeight.Medium)
                        Text("Разблокировано за 5 ежедневных заказов", fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }

            Spacer(modifier = Modifier.height(180.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScreen1() {
    ExampleTheme {
        Screen1(
            count = 42,
            level = "СУПЕР-ГЕРОЙ",
            onIncrement = {}
        )
    }
}
