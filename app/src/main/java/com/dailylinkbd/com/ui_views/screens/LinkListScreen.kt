package com.dailylinkbd.com.ui_views.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dailylinkbd.com.domain.LinkItem
import com.dailylinkbd.com.ui_views.LinkViewModel

@Composable
fun LinkListScreen(
    modifier: Modifier = Modifier,
    category: String,
    viewModel: LinkViewModel = viewModel()
) {

    val links = viewModel.getLinks(category)

    LazyColumn {
        items(links) { item ->
            LinkCard(item)
        }
    }
}

@Composable
fun LinkCard(item: LinkItem) {

    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(Modifier.padding(12.dp)) {

            Text(item.title, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(6.dp))

            Button(onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(item.url))
                context.startActivity(intent)
            }) {
                Text("Open")
            }
        }
    }
}