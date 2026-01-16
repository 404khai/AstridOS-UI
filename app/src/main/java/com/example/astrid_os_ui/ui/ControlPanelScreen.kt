package com.example.astrid_os_ui.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.astrid_os_ui.ui.theme.*

@Composable
fun ControlPanelScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Background Image Placeholder (Blurred effect simulated with gradient/overlay)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF2C2520),
                            Color(0xFF1A1612)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 48.dp)
        ) {
            Header()
            Spacer(modifier = Modifier.height(28.dp))
            TopGrids()
            Spacer(modifier = Modifier.height(16.dp))
            MiddleSection()
            Spacer(modifier = Modifier.height(16.dp))
            BottomTilesRow()
            Spacer(modifier = Modifier.weight(1f))
            Footer()
        }
    }
}

@Composable
fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "12:27 PM",
            color = Color.White,
            style = MaterialTheme.typography.displayLarge.copy(fontSize = 28.sp)
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.PhoneInTalk, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Icon(Icons.Rounded.Wifi, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Icon(Icons.Rounded.BatteryFull, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
        }
    }
}

@Composable
fun TopGrids() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ControlTile(Modifier.weight(1f), Icons.Rounded.Wifi, "Wi-Fi")
            ControlTile(Modifier.weight(1f), Icons.Rounded.Link, "NearLink")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ControlTile(Modifier.weight(1f), Icons.Rounded.SignalCellular4Bar, "Mobile Data")
            ControlTile(Modifier.weight(1f), Icons.Rounded.AirplanemodeActive, "Airplane Mode")
        }
    }
}

@Composable
fun ControlTile(modifier: Modifier, icon: ImageVector, label: String) {
    Surface(
        modifier = modifier.height(68.dp),
        shape = RoundedCornerShape(34.dp),
        color = TileBackground
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(label, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun MiddleSection() {
    Row(modifier = Modifier.height(190.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        // Astrid Buds Tile
        Surface(
            modifier = Modifier
                .weight(1.2f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(32.dp),
            color = TileBackground
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Rounded.Headset, contentDescription = null, tint = Color.White, modifier = Modifier.size(56.dp))
                Spacer(modifier = Modifier.height(12.dp))
                Text("Astrid Buds V", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                Text("57%", color = TextGray, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(Color.White))
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.4f)))
                }
            }
        }

        // Sliders
        ControlSlider(Modifier.weight(0.4f), Icons.Rounded.LightMode, 0.7f)
        ControlSlider(Modifier.weight(0.4f), Icons.Rounded.VolumeUp, 0.6f)
    }
}

@Composable
fun ControlSlider(modifier: Modifier, icon: ImageVector, progress: Float) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(32.dp))
            .background(TileBackground)
    ) {
        // Value fill
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(progress)
                .align(Alignment.BottomCenter)
                .background(SliderAccent)
        )
        Icon(
            icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 20.dp)
                .size(24.dp)
        )
    }
}

@Composable
fun BottomTilesRow() {
    Row(modifier = Modifier.height(190.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Flashlight, Rotate, Night
            Surface(
                shape = RoundedCornerShape(30.dp),
                color = TileBackground,
                modifier = Modifier.fillMaxWidth().height(64.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.FlashlightOn, contentDescription = null, tint = Color.White)
                    Icon(Icons.Rounded.ScreenRotation, contentDescription = null, tint = Color.White)
                    Icon(Icons.Rounded.Nightlight, contentDescription = null, tint = Color.White)
                }
            }
            // Sound Profile Toggle
            Surface(
                shape = RoundedCornerShape(32.dp),
                color = TileBackground,
                modifier = Modifier.fillMaxWidth().height(64.dp)
            ) {
                Row(
                    modifier = Modifier.padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = {}) {
                        Icon(Icons.Rounded.Notifications, contentDescription = null, tint = Color.White)
                    }
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFF635F5C), // Slightly lighter gray for active
                        modifier = Modifier.size(56.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.NotificationsOff, contentDescription = null, tint = Color.White)
                        }
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Rounded.Vibration, contentDescription = null, tint = Color.White)
                    }
                }
            }
        }

        // Media Player
        Surface(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            shape = RoundedCornerShape(32.dp),
            color = Color.DarkGray
        ) {
            Box {
                // Mock album art background
                Box(modifier = Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(Color.Gray, Color.Black))
                ))
                
                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
                    }
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.SkipPrevious, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                        Surface(
                            shape = CircleShape,
                            color = Color.White,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Rounded.Pause, contentDescription = null, tint = Color.Black)
                            }
                        }
                        Icon(Icons.Rounded.SkipNext, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun Footer() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = ActiveAppBackground,
            modifier = Modifier.height(52.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.size(28.dp),
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFF1DB954) // Spotify Green
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text("1 active app", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            }
        }
        
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Surface(
                modifier = Modifier.size(52.dp),
                shape = CircleShape,
                color = ActiveAppBackground
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Rounded.Settings, contentDescription = null, tint = Color.White, modifier = Modifier.size(26.dp))
                }
            }
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(Color.Gray) // User profile placeholder
            ) {
                 // Placeholder for avatar image
            }
        }
    }
}
