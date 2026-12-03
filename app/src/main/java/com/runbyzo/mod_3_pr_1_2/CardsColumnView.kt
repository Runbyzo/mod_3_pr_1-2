package com.runbyzo.mod_3_pr_1_2

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.runbyzo.mod_3_pr_1_2.ui.theme.forPictures

// task 1
data class Card(
    @DrawableRes val cardPicture: Int,
    val cardName: String,
    val cardContent: String
)

@Composable
fun CardRow(card: Card){
    Box(){}
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp)
        .clip(MaterialTheme.shapes.medium)
        .background(MaterialTheme.colorScheme.surfaceContainer)){

        Image(modifier = Modifier
            .height(128.dp)
            .width(128.dp)
            .clip(shape = MaterialTheme.shapes.small),
            painter = painterResource(id = card.cardPicture),
            contentDescription = card.cardName)

        Column(modifier = Modifier
            .padding(start = 10.dp)) {
            Text(text = card.cardName)

            Text(card.cardContent)
        }
    }
}


@Composable
fun ColumnPage(someList: List<Card>){
    LazyColumn(modifier = Modifier.padding(top = 25.dp), verticalArrangement = Arrangement.SpaceBetween) {
        items(items = someList){ item ->
            CardRow(item)
        }
    }
}

