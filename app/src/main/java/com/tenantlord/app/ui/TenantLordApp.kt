package com.tenantlord.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tenantlord.app.data.Listing
import com.tenantlord.app.data.MessagePreview
import com.tenantlord.app.data.SampleData

@Composable
fun TenantLordApp() {
    TenantLordTheme {
        TenantLordHome()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TenantLordHome() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Tenant Lord") })
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Find nearby rentals faster",
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Browse verified listings and message landlords directly.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = {}) {
                    Text("Start searching")
                }
            }

            item {
                SectionHeader(title = "Featured listings")
            }
            items(SampleData.featuredListings) { listing ->
                ListingCard(listing)
            }

            item {
                SectionHeader(title = "Recent messages")
            }
            items(SampleData.messagePreviews) { message ->
                MessageCard(message)
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium
    )
}

@Composable
private fun ListingCard(listing: Listing) {
    Card {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = listing.title, style = MaterialTheme.typography.titleMedium)
            Text(text = listing.address, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "$${listing.price} / month • ${listing.bedrooms} bed • ${listing.bathrooms} bath",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = listing.description, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun MessageCard(message: MessagePreview) {
    Card {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = message.listingTitle, style = MaterialTheme.typography.titleSmall)
            Text(text = message.lastMessage, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = message.lastUpdated, style = MaterialTheme.typography.labelSmall)
        }
    }
}
