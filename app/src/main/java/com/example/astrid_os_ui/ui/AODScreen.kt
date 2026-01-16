package com.example.astrid_os_ui.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.astrid_os_ui.ui.theme.*

@Composable
fun AODScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxHeight().padding(vertical = 60.dp)
        ) {
            // Date
            Text(
                text = "Wed, Jan 14th",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Central Blob Shape (Mocking the design)
            Box(
                modifier = Modifier
                    .size(280.dp)
                    .clip(GenericShape { size, _ ->
                        moveTo(size.width * 0.2f, size.height * 0.1f)
                        quadraticBezierTo(size.width * 0.5f, 0f, size.width * 0.8f, size.height * 0.2f)
                        quadraticBezierTo(size.width, size.height * 0.4f, size.width * 0.9f, size.height * 0.7f)
                        quadraticBezierTo(size.width * 0.7f, size.height, size.width * 0.4f, size.height * 0.9f)
                        quadraticBezierTo(0f, size.height * 0.7f, size.width * 0.1f, size.height * 0.4f)
                        quadraticBezierTo(size.width * 0.1f, size.height * 0.2f, size.width * 0.2f, size.height * 0.1f)
                    })
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFFFF80AB), Color(0xFF880E4F))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Mock Tree/Landscape inside the blob
                Icon(
                    Icons.Rounded.Park,
                    contentDescription = null,
                    tint = Color(0xFF4A148C).copy(alpha = 0.6f),
                    modifier = Modifier.size(120.dp).align(Alignment.BottomEnd).offset(x = (-20).dp, y = (-40).dp)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Time
            Text(
                text = "7:51 PM",
                color = Color.White,
                fontSize = 48.sp,
                fontWeight = FontWeight.Black,
                style = MaterialTheme.typography.displayLarge // Bold Italic
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Status Icons
            Row(
                modifier = Modifier.fillMaxWidth(0.6f),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Rounded.BatteryFull, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
                Box {
                    Icon(Icons.Rounded.Notifications, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
                    // Notification dot
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(androidx.compose.foundation.shape.CircleShape)
                            .background(Color.Gray)
                            .align(Alignment.TopEnd)
                            .offset(x = 4.dp, y = (-4).dp)
                    )
                }
                Icon(Icons.Rounded.Headset, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
            }

            Spacer(modifier = Modifier.weight(1f))

            // Music Info
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Dream it Possible - Del...",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
