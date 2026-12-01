package com.example.singlechannelradio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.compose.material3.DropdownMenuItem

import androidx.compose.material3.TextField
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.DisposableEffect
import androidx.compose.material3.ExperimentalMaterial3Api

data class RadioStation(
    val country: String,
    val name: String,
    val streamUrl: String
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RadioScreen()
        }
    }
}

@Composable
fun RadioScreen() {

    val stations = listOf(
        RadioStation(
            "US",
            "977 Hits",
            "https://playerservices.streamtheworld.com/api/livestream-redirect/977_HITS.mp3"
        ),
        RadioStation(
            "US",
            "Smooth Jazz",
            "https://playerservices.streamtheworld.com/api/livestream-redirect/WNWVFM.mp3"
        ),
        RadioStation(
            "US",
            "Classic Rock",
            "https://playerservices.streamtheworld.com/api/livestream-redirect/KYCHFM.mp3"
        ),
        RadioStation(
            "India",
            "Bollywood Gaane Purane",
            "https://stream.zeno.fm/6n6ewddtad0uv"
        ),

        RadioStation(
            "India",
            "Goldy Evergreen",
            "https://stream.zeno.fm/n2fd0edh9k8uv"
        ),

        RadioStation(
            "India",
            "AIR FM Gold Delhi",
            "https://airhlspush.pc.cdn.bitgravity.com/httppush/hlspbaudio005/hlspbaudio00564kbps.m3u8"
        ),

        RadioStation(
            "India",
            "Hits Of Bollywood",
            "http://stream.zeno.fm/8ty8szwpwfeuv"
        ),

        RadioStation(
            "India",
            "Hits Of Lata Mangeshkar",
            "http://stream.zeno.fm/g95zm67prfhvv"
        ),

        RadioStation(
            "India",
            "Hits Of Kishore Kumar",
            "http://stream.zeno.fm/pg6rqp8ztm0uv"
        ),

        RadioStation(
            "UK",
            "UK Radio Network - Greatest Hits",
            "https://zeno.fm/radio/somerset-radio-ukx73tsnrq01zuv"
        ),
        RadioStation(
            "UK",
            "BBC World Service",
            //"https://stream.live.vc.bbcmedia.co.uk/bbc_world_service\"
            streamUrl = "https://stream.live.vc.bbcmedia.co.uk/bbc_world_service"
        ),


        )

    val countries = listOf(
        "India",
        "UK",
        "UAE",
        "US"
    )
    val context = LocalContext.current

    val player = remember {
        ExoPlayer.Builder(context).build()
    }

    DisposableEffect(Unit) {
        onDispose {
            player.release()
        }
    }

    var selectedCountry by remember {
        mutableStateOf("India")
    }
    var selectedStation by remember {
        mutableStateOf<RadioStation?>(null)
    }

    val filteredStations = stations.filter {
        it.country == selectedCountry
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Internet Radio",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Country: $selectedCountry"
        )

        Spacer(modifier = Modifier.height(16.dp))

        CountryDropdown(
            countries = countries,
            selectedCountry = selectedCountry,
            onCountrySelected = {
                selectedCountry = it
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Stations (${filteredStations.size})",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn {


            items(filteredStations) { station ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            selectedStation = station
                        }
                ) {

                    Text(
                        text = station.name,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

        }
        selectedStation?.let { station ->

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Selected: ${station.name}"
            )

            Row {

                Button(
                    onClick = {

                        player.stop()

                        val mediaItem =
                            MediaItem.fromUri(station.streamUrl)

                        player.setMediaItem(mediaItem)
                        player.prepare()
                        player.play()

                    }
                ) {
                    Text("Play")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        player.stop()
                    }
                ) {
                    Text("Stop")
                }
            }
        }
    }
    Text(
        text = "Stations count = ${stations.size}"
    )



}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryDropdown(
    countries: List<String>,
    selectedCountry: String,
    onCountrySelected: (String) -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = {
            expanded = !expanded
        }
    ) {

        TextField(
            value = selectedCountry,
            onValueChange = {},
            readOnly = true,
            label = {
                Text("Country")
            },
            modifier = Modifier.menuAnchor()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {

            countries.forEach { country ->

                DropdownMenuItem(
                    text = {
                        Text(country)
                    },
                    onClick = {

                        onCountrySelected(country)
                        expanded = false
                    }
                )
            }
        }
    }
}
