package com.obie.weeksevenandeight0706012410007soal2.ui.view


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.obie.weeksevenandeight0706012410007soal2.ui.uistate.DetailDataStatusUIState
import com.obie.weeksevenandeight0706012410007soal2.ui.viewmodel.ArtistViewModel

@Composable
fun DetailMenu(
    viewModel: ArtistViewModel
){
    val dataStatus = viewModel.detailDataStatus

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF282828)),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF191E1E))
                .padding(top = 40.dp, bottom = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when(dataStatus){
                is DetailDataStatusUIState.Start -> {

                }

                is DetailDataStatusUIState.Loading -> {
                    Text(
                        text = "Loading...",
                        color = Color(0xFFDCDCBE),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Light
                    )
                }

                is DetailDataStatusUIState.Success -> {
                    Text(
                        text = dataStatus.data.albumDetailResponse.album.firstOrNull()?.strAlbum ?: "Unknown Album",
                        color = Color(0xFFDCDCBE),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Light,
                        textAlign = TextAlign.Center
                    )
                }

                is DetailDataStatusUIState.Error -> {
                    Text(
                        text = "Error",
                        color = Color(0xFFDCDCBE),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Light
                    )
                }
            }
        }


        when(dataStatus){
            is DetailDataStatusUIState.Start -> {

            }

            is DetailDataStatusUIState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = Color(0xFFCDAF4C),
                        strokeWidth = 4.dp,
                        modifier = Modifier.size(50.dp)
                    )
                }
            }

            is DetailDataStatusUIState.Success -> {
                val albumData = dataStatus.data.albumDetailResponse.album.firstOrNull()
                val trackList = dataStatus.data.trackResponse.track

                if (albumData != null) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, end = 20.dp)
                    ) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFF191E1E)
                                )
                            ) {
                                AsyncImage(
                                    model = dataStatus.data.albumDetailResponse.album[0].strAlbumThumb,
                                    contentDescription = "Album Art",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                )

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp)
                                ) {
                                    Text(
                                        text = albumData.strAlbum,
                                        color = Color(0xFFDCDCBE),
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Light,
                                        modifier = Modifier.padding(top = 12.dp)
                                    )

                                    Text(
                                        text = "${albumData.intYearReleased} • ${albumData.strGenre}",
                                        color = Color(0xFFB0B0B0),
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Light,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )

                                    Text(
                                        text = albumData.strDescription?.toString() ?: "No description available",
                                        color = Color(0xFFB0B0B0),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Light,
                                        modifier = Modifier.padding(top = 8.dp)
                                    )
                                }
                            }
                        }


                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 20.dp)
                            ) {
                                Text(
                                    text = "Tracks",
                                    color = Color(0xFFCDAF4C),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Normal,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                )
                            }
                        }


                        if (!trackList.isNullOrEmpty()) {
                            items(trackList) { track ->
                                TrackComponent(track, trackList.indexOf(track))
                                HorizontalDivider(
                                    color = Color(0xFF3C3C3C),
                                    thickness = 1.dp
                                )
                            }
                        }
                    }
                }
            }

            is DetailDataStatusUIState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = dataStatus.errorMessage,
                        color = Color(0xFFDCDCBE),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }
        }
    }
}
