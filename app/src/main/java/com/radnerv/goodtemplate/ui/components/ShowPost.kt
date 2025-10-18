package com.radnerv.goodtemplate.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.radnerv.goodtemplate.data.Post
import com.radnerv.goodtemplate.ui.theme.AppTypography
import com.radnerv.goodtemplate.ui.theme.GoodTemplateTheme
import io.ktor.websocket.Frame

@Composable
fun ShowPost(modifier: Modifier= Modifier,post: Post) {
    Card(
        modifier=modifier.padding(8.dp)
            .fillMaxWidth()
    ){
        Column(modifier = modifier.padding(16.dp)) {
            Text(text = post.title, style = AppTypography.titleMedium)
            Spacer(modifier=modifier.height(4.dp))
            Text(text = post.body, style = AppTypography.bodyMedium)
        }
    }
}