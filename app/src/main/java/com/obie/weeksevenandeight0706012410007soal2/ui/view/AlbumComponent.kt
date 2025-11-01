package com.obie.weeksevenandeight0706012410007soal2.ui.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.obie.weeksevenandeight0706012410007soal2.ui.model.Album

@Composable
fun AlbumComponent(
    album: Album,
    onClick: () -> Unit
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
            .clickable{onClick()},
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF191E1E)
        )
    ) {
        AsyncImage(
            model = album.strAlbumThumb,
            contentDescription = "Album Thumbnail",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(200.dp)
        )

        Column(
            modifier = Modifier
                .padding(12.dp)
        ) {
            Text(
                text = album.strAlbum,
                color = Color(0xFFDCDCBE),
                fontSize = 14.sp,
                fontWeight = FontWeight.Light
            )

            Text(
                text = "${album.intYearReleased} • ${album.strGenre}",
                color = Color(0xFFB0B0B0),
                fontSize = 12.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
