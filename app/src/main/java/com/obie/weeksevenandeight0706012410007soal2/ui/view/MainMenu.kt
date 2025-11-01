package com.obie.weeksevenandeight0706012410007soal2.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.obie.weeksevenandeight0706012410007soal2.ui.uistate.ArtistDataStatusUIState
import com.obie.weeksevenandeight0706012410007soal2.ui.viewmodel.ArtistViewModel

@Composable
fun MainMenu(
    viewModel: ArtistViewModel,
    navController: NavHostController
){
    val dataStatus = viewModel.artistDataStatus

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
                is ArtistDataStatusUIState.Start -> {

                }

                is ArtistDataStatusUIState.Loading -> {
                    Text(
                        text = "Loading...",
                        color = Color(0xFFDCDCBE),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Light
                    )
                }

                is ArtistDataStatusUIState.Success -> {
                    Text(
                        text = dataStatus.data.artistResponse.artists[0].strArtist,
                        color = Color(0xFFDCDCBE),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Light
                    )
                }

                is ArtistDataStatusUIState.Error -> {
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
            is ArtistDataStatusUIState.Start -> {

            }

            is ArtistDataStatusUIState.Loading -> {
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

            is ArtistDataStatusUIState.Success -> {
                Box(
                    modifier = Modifier
                        .padding(start = 20.dp, end = 20.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .fillMaxWidth()
                        .size(width = 200.dp, height = 320.dp)
                ) {
                    AsyncImage(
                        model = dataStatus.data.artistResponse.artists[0].strArtistThumb,
                        contentDescription = "Artist Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                    )
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .align(Alignment.BottomStart)
                    ) {
                        Text(
                            text = dataStatus.data.artistResponse.artists[0].strArtist,
                            color = Color(0xFFDCDCBE),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Light
                        )

                        Text(
                            text = dataStatus.data.artistResponse.artists[0].strGenre,
                            color = Color(0xFFDCDCBE),
                            fontSize = 13.sp,
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp)
                ) {
                    Text(
                        text = "Albums",
                        color = Color(0xFFDCDCBE),
                        fontSize = 15.sp,
                    )

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(dataStatus.data.albumResponse.album) { album ->
                            AlbumComponent(album = album, onClick = {
                                viewModel.getDetailMenu(album.idAlbum, navController)
                            })
                        }
                    }
                }
            }

            is ArtistDataStatusUIState.Error -> {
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
