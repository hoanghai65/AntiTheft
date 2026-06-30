package com.example.antitheftdemo.screen.home

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.antitheftdemo.receiver.BroadCastDetection

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigation: () -> Unit
) {

    val broadcastReceiver = BroadCastDetection()
    val context = LocalContext.current
    Surface() {
        HomeContent(modifier = modifier) {
            broadcastReceiver.listen(context = context, intent = Intent(), homeItem = it,broadcastReceiver)
        }
    }
}

@Composable
fun HomeContent(modifier: Modifier, onClick: (HomeItem) -> Unit = {}) {
    var listItem by remember {
        mutableStateOf(listItem)
    }
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(listItem) { item ->
            ItemContent(
                homeItem = item,
                onClick = { itemSelected ->
                    listItem = listItem.map { homeItem ->
                        if (homeItem == itemSelected) {
                            onClick(item)
                            homeItem.copyWithSelection(true)
                        } else {
                            homeItem.copyWithSelection(false)
                        }
                    }
                }
            )
        }
    }
}

@Composable
fun ItemContent(homeItem: HomeItem, onClick: (HomeItem) -> Unit) {

    Box(
        modifier = Modifier
            .clickable(onClick = {
                onClick(homeItem)
            })
            .fillMaxSize()
            .background(
                color = if (homeItem.isSelected) Color(0xFF0075FF) else Color.White,
                shape = RoundedCornerShape(16.dp),
            )
            .clip(RoundedCornerShape(16.dp))
    )
    {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp)
                .size(195.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // image home item
            Image(
                modifier = Modifier.size(80.dp),
                painter = painterResource(homeItem.icon),
                contentDescription = homeItem.title
            )
            // title home item
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 15.dp),
                text = homeItem.title,
                textAlign = TextAlign.Center,
                style = TextStyle(
                    color = if (homeItem.isSelected) Color.White else Color.Black,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            //  description home item
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                text = homeItem.description,
                textAlign = TextAlign.Center,
                style = TextStyle(
                    color = if (homeItem.isSelected) Color.White else Color.Gray,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Normal
                )
            )
        }
    }
}


@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen() {}
}
