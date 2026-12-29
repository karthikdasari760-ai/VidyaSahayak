package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GppGood
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppLanguage
import com.example.data.AppStrings
import com.example.data.BiText
import com.example.ui.components.SectionHeader
import com.example.ui.components.TrustReminderBanner
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.OnGoldContainer

@Composable
fun AboutScreen(
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_about_illustration)
    } else {
        null
    }

    val principles = listOf(
        Triple(
            Icons.Filled.VerifiedUser,
            BiText("No Invented Scheme Data", "ఊహాజనిత పథకాల వివరాలు లేవు"),
            BiText(
                "We never make up scholarship amounts, income ceilings, or closing dates. Official portals are linked directly so you verify live facts.",
                "స్కాలర్‌షిప్ మొత్తాలు, ఆదాయ పరిమితులు లేదా చివరి తేదీలను మేము ఎప్పుడూ ఊహించి రాయము. అధికారిక పోర్టల్ లింకులను నేరుగా ఇస్తాము."
            )
        ),
        Triple(
            Icons.Filled.Translate,
            BiText("Bilingual English & Telugu", "తెలుగు & ఇంగ్లీష్ సహాయం"),
            BiText(
                "Built for rural students and first-generation families so parents and students can read every step together with confidence.",
                "గ్రామీణ విద్యార్థులు మరియు మొదటి తరం కుటుంబాలు ప్రతి దశను సులభంగా అర్థం చేసుకునేలా తెలుగు & ఇంగ్లీషులో రూపొందించబడింది."
            )
        ),
        Triple(
            Icons.Filled.GppGood,
            BiText("Free & Privacy-First", "ఉచితం & సురక్షితం"),
            BiText(
                "No secret API keys, no forced account sign-in, and no fee to use vidyaSahayak. Your document checklist saves strictly on your phone.",
                "ఎలాంటి ఫీజు లేదా లాగిన్ అవసరం లేదు. మీ పత్రాల జాబితా మీ ఫోన్‌లోనే సురక్షితంగా సేవ్ అవుతుంది."
            )
        ),
        Triple(
            Icons.Filled.Mic,
            BiText("Live Gemini Voice & Honest Status", "లైవ్ Gemini వాయిస్ & నిజాయితీ స్థితి"),
            BiText(
                "Uses Google's Gemini Live API (models/gemini-4-live) for real-time Telugu and English voice chat. Connection status is only shown as Connected after the live server responds — never simulated.",
                "రియల్-టైమ్ తెలుగు మరియు ఇంగ్లీష్ వాయిస్ చాట్ కోసం Google Gemini Live API (models/gemini-4-live)ను ఉపయోగిస్తుంది. సర్వర్ కనెక్ట్ అయిన తర్వాతే 'కనెక్ట్ అయింది' అని చూపిస్తుంది."
            )
        )
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                title = AppStrings.aboutTitle.get(language),
                subtitle = AppStrings.tagline.get(language),
                lastVerified = "Dec 2026",
                language = language,
                modifier = Modifier.widthIn(max = 900.dp)
            )
        }

        item {
            AsyncImage(
                model = R.drawable.img_about_illustration,
                contentDescription = "Indian student and parents reviewing an education roadmap",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(18.dp))
            )
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Groups,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = AppStrings.aboutMissionTitle.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        text = AppStrings.aboutMissionBody.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = AppStrings.aboutTrustTitle.get(language),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                principles.forEach { (icon, title, body) ->
                    PrincipleCard(
                        icon = icon,
                        title = title.get(language),
                        body = body.get(language)
                    )
                }
            }
        }

        item {
            TrustReminderBanner(
                language = language,
                modifier = Modifier.widthIn(max = 900.dp)
            )
        }
    }
}

@Composable
private fun PrincipleCard(
    icon: ImageVector,
    title: String,
    body: String
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(GoldContainer, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = OnGoldContainer,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
