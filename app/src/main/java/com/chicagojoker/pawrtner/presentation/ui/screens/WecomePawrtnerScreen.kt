package com.chicagojoker.pawrtner.presentation.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.chicagojoker.pawrtner.R

@Composable
fun WelcomePawrtnerScreen(onGetStarted: () -> Unit = {}) {
    val spaceXs = 8.dp
    val spaceSm = 12.dp
    val spaceMd = 16.dp
    val spaceLg = 24.dp

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0.dp),
    ) { inner ->
        Box(
            Modifier
                .padding(inner)
                .statusBarsPadding()
                .fillMaxSize()
        ){
            Column(
                modifier = Modifier
                    .align(Alignment.Center)    // <-- magic line
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    "Pawrtner",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        platformStyle = PlatformTextStyle(includeFontPadding = false),
                        lineHeightStyle = LineHeightStyle(
                            alignment = LineHeightStyle.Alignment.Center,
                            trim = LineHeightStyle.Trim.Both
                        )
                    ),
                    fontSize = 55.sp,
                    modifier = Modifier.padding(top = spaceLg, bottom = spaceSm)
                )
                //Lottie Impl
                val comp by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.dog_welcome))
                val prog by animateLottieCompositionAsState(
                    comp,
                    iterations = LottieConstants.IterateForever
                )
                LottieAnimation(
                    composition = comp,
                    progress = { prog },
                    modifier = Modifier
                        .fillMaxWidth(0.88f)     // was ~0.62–0.75 → make it pop
                        .widthIn(max = 420.dp)   // cap for tablets
                        .aspectRatio(1f)
                        .padding(top = spaceXs, bottom = spaceSm),
                    contentScale = ContentScale.Fit
                )

                Text(
                    "Welcome to Pawrtner!",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                    fontSize = 27.sp,
                    modifier = Modifier.padding(top = spaceSm)
                )

                Text(
                    "Discover information about our various breeds",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.70f),
                    fontSize = 15.sp,
                    modifier = Modifier.padding(top = 6.dp, bottom = spaceMd)
                )

                // ✅ CTA sits right under the caption
                Button(
                    onClick = onGetStarted,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(95.dp)
                        .navigationBarsPadding() // avoid the gesture bar
                        .padding(bottom = 8.dp),
                    shape = MaterialTheme.shapes.large,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF3A7DFF),
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) { Text(
                    "Get Started",
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 18.sp
                ) }

                // Keep just a tiny breather before the bottom bar
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}