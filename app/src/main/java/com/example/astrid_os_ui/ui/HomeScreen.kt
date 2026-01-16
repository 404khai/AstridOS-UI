package com.example.astrid_os_ui.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.astrid_os_ui.ui.theme.*

@Composable
fun HomeScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF003833)) // Dark teal base
    ) {
        // Mock Mountain Background with gradients
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to Color(0xFF004D40),
                        0.5f to Color(0xFF00695C),
                        0.8f to Color(0xFF00332E),
                        1.0f to Color(0xFF001A17)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 56.dp)
        ) {
            HomeHeader()
            Spacer(modifier = Modifier.height(36.dp))
            AppWidgetsSection()
            Spacer(modifier = Modifier.height(40.dp))
            NowPlayingBar()
            Spacer(modifier = Modifier.weight(1f))
            Dock()
        }
    }
}

@Composable
fun HomeHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        // Vertical Clock using the custom displayLarge style (Italic/Bold)
        Column {
            ClockDigit("1")
            ClockDigit("2")
            ClockDigit("2")
            ClockDigit("7")
        }

        // Jagged Character Card Mock
        Surface(
            modifier = Modifier
                .size(width = 210.dp, height = 170.dp)
                .clip(RoundedCornerShape(topStart = 64.dp, bottomEnd = 64.dp, topEnd = 16.dp, bottomStart = 16.dp))
                .clickable { /* Placeholder action */ },
            color = Color.White.copy(alpha = 0.1f),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF4DB6AC).copy(alpha = 0.4f))
        ) {
            Box(contentAlignment = Alignment.Center) {
                // Mock Character "O X" face
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.RadioButtonUnchecked, contentDescription = null, tint = Color.White, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Rounded.Close, contentDescription = null, tint = Color.White, modifier = Modifier.size(36.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ClockDigit(digit: String) {
    Text(
        text = digit,
        color = Color.White.copy(alpha = 0.85f),
        fontSize = 76.sp,
        fontWeight = FontWeight.Black,
        lineHeight = 64.sp,
        style = MaterialTheme.typography.displayLarge
    )
}

@Composable
fun AppWidgetsSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left Column Widget (3 items)
        Surface(
            modifier = Modifier.width(78.dp).height(200.dp),
            shape = RoundedCornerShape(39.dp),
            color = Color.White.copy(alpha = 0.15f)
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(vertical = 12.dp),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AppIcon(Color(0xFFFF9100), Icons.Rounded.MenuBook) // Books
                AppIcon(Color(0xFFFF4081), Icons.Rounded.MusicNote) // Music
                AppIcon(Color(0xFFBA68C8), Icons.Rounded.AutoAwesome) // Flowers/Photos
            }
        }

        // Center Widget (Heart Card)
        Surface(
            modifier = Modifier.size(136.dp).clickable { /* Placeholder */ },
            shape = RoundedCornerShape(34.dp),
            color = Color.White
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    Icons.Rounded.Favorite, 
                    contentDescription = null, 
                    tint = Color(0xFF2979FF), 
                    modifier = Modifier.size(76.dp)
                )
            }
        }

        // Right Column Widget (2 items)
        Surface(
            modifier = Modifier.width(78.dp).height(180.dp),
            shape = RoundedCornerShape(39.dp),
            color = Color.White.copy(alpha = 0.15f)
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    modifier = Modifier.size(58.dp),
                    shape = RoundedCornerShape(22.dp),
                    color = Color.White
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Rounded.Face, contentDescription = null, tint = Color(0xFF7C4DFF), modifier = Modifier.size(42.dp))
                    }
                }
                AppIcon(Color(0xFF212121), Icons.Rounded.Cloud)
            }
        }
    }
}

@Composable
fun AppIcon(color: Color, icon: ImageVector) {
    Surface(
        modifier = Modifier.size(52.dp).clickable { /* Placeholder */ },
        shape = RoundedCornerShape(18.dp),
        color = color
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(30.dp))
        }
    }
}

@Composable
fun NowPlayingBar() {
    Surface(
        modifier = Modifier.fillMaxWidth().height(100.dp),
        shape = RoundedCornerShape(50.dp),
        color = Color(0xFF00796B).copy(alpha = 0.85f),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Album Art Placeholder
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF263238))
            ) {
                Icon(Icons.Rounded.Album, contentDescription = null, tint = Color.White, modifier = Modifier.align(Alignment.Center).size(48.dp))
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text("Iris Out", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 21.sp)
                Text("Kenshi Yonezu", color = Color.White.copy(alpha = 0.7f), fontSize = 15.sp)
            }

            // Playback Controls Group
            Surface(
                modifier = Modifier.width(150.dp).height(68.dp),
                shape = RoundedCornerShape(34.dp),
                color = Color(0xFF004D40).copy(alpha = 0.5f)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.SkipPrevious, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp).clickable { /* Skip */ })
                    Surface(
                        modifier = Modifier.size(44.dp).clickable { /* Play/Pause */ },
                        shape = CircleShape,
                        color = Color.White
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.Pause, contentDescription = null, tint = Color.Black, modifier = Modifier.size(26.dp))
                        }
                    }
                    Icon(Icons.Rounded.SkipNext, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp).clickable { /* Next */ })
                }
            }
        }
    }
}

@Composable
fun Dock() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(104.dp),
        shape = RoundedCornerShape(52.dp),
        color = Color.Black.copy(alpha = 0.35f)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 30.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DockApp(Color(0xFFEF5350), Icons.Rounded.Adb) // App 1
            DockApp(Color(0xFF42A5F5), Icons.Rounded.Sms) // Messages
            DockApp(Color(0xFFFFFFFF), Icons.Rounded.Map) // Maps
            DockApp(Color(0xFF1DB954), Icons.Rounded.GraphicEq) // Spotify-like
        }
    }
}

@Composable
fun DockApp(color: Color, icon: ImageVector) {
    Surface(
        modifier = Modifier.size(64.dp).clickable { /* Open App */ },
        shape = RoundedCornerShape(20.dp),
        color = color
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = if (color == Color.White) Color.Black else Color.White, modifier = Modifier.size(34.dp))
        }
    }
}
