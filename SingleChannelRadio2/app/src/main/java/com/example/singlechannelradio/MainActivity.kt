package com.example.singlechannelradio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

data class RadioStation(
    val name: String,
    val url: String
)

val stations = listOf(
    RadioStation(
        "977 Hits",
        "https://playerservices.streamtheworld.com/api/livestream-redirect/977_HITS.mp3"
    ),
    RadioStation(
        "Smooth Jazz",
        "https://playerservices.streamtheworld.com/api/livestream-redirect/WNWVFM.mp3"
    ),
    RadioStation(
        "Classic Rock",
        "https://playerservices.streamtheworld.com/api/livestream-redirect/KYCHFM.mp3"
    ),
    RadioStation(
            "Bollywood Gaane Purane",
    "https://stream.zeno.fm/6n6ewddtad0uv"
    ),

    RadioStation(
    "Goldy Evergreen",
    "https://stream.zeno.fm/n2fd0edh9k8uv"
    ),

    RadioStation(
    "AIR FM Gold Delhi",
    "https://airhlspush.pc.cdn.bitgravity.com/httppush/hlspbaudio005/hlspbaudio00564kbps.m3u8"
    ),

    RadioStation(
    "Hits Of Bollywood",
    "http://stream.zeno.fm/8ty8szwpwfeuv"
    ),

    RadioStation(
    "Hits Of Lata Mangeshkar",
    "http://stream.zeno.fm/g95zm67prfhvv"
    ),

    RadioStation(
    "Hits Of Kishore Kumar",
    "http://stream.zeno.fm/pg6rqp8ztm0uv"
    )
)

class MainActivity : ComponentActivity() {

    private lateinit var player: ExoPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        player = ExoPlayer.Builder(this).build()

        player.setMediaItem(
            MediaItem.fromUri(stations[0].url)
        )
        player.prepare()

        setContent {
            RadioScreen(player)
        }
    }

    override fun onDestroy() {
        player.release()
        super.onDestroy()
    }
}

@Composable
fun RadioScreen(player: ExoPlayer) {

    var isPlaying by remember {
        mutableStateOf(false)
    }

    var selectedStation by remember {
        mutableStateOf(stations[0])
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "📻",
                fontSize = 72.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Internet Radio",
                fontSize = 28.sp,
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = selectedStation.name,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            stations.forEach { station ->

                Button(
                    onClick = {

                        selectedStation = station

                        player.stop()

                        player.setMediaItem(
                            MediaItem.fromUri(station.url)
                        )

                        player.prepare()
                        player.play()

                        isPlaying = true
                    }
                ) {
                    Text(station.name)
                }

                Spacer(
                    modifier = Modifier.height(8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {

                    if (isPlaying) {
                        player.pause()
                    } else {
                        player.play()
                    }

                    isPlaying = !isPlaying
                }
            ) {
                Text(
                    if (isPlaying) "Pause"
                    else "Play"
                )
            }
        }
    }
}
