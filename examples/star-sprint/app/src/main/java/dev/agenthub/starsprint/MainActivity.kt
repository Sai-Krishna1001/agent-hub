package dev.agenthub.starsprint

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.random.Random

private val Night = Color(0xFF101426)
private val Panel = Color(0xFF1B2138)
private val Violet = Color(0xFF9B8CFF)
private val Gold = Color(0xFFFFD66B)
private val Mint = Color(0xFF80F0D1)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(primary = Violet, background = Night, surface = Panel)) {
                StarSprintGame()
            }
        }
    }
}

@Composable
private fun StarSprintGame() {
    var playing by remember { mutableStateOf(false) }
    var seconds by remember { mutableIntStateOf(30) }
    var score by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var best by rememberSaveable { mutableIntStateOf(0) }
    var targetX by remember { mutableFloatStateOf(.48f) }
    var targetY by remember { mutableFloatStateOf(.48f) }

    LaunchedEffect(playing) {
        if (playing) {
            while (seconds > 0) {
                delay(1_000)
                seconds -= 1
            }
            playing = false
            best = maxOf(best, score)
        }
    }

    fun startGame() {
        score = 0
        streak = 0
        seconds = 30
        targetX = .45f
        targetY = .45f
        playing = true
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Night) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF171B32), Night)))
                .padding(horizontal = 22.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("STAR SPRINT", color = Violet, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("Catch the glow", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                }
                Text("✦  $best", color = Gold, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                ScoreTile("SCORE", score.toString(), Modifier.weight(1f), Color.White)
                ScoreTile("TIME", "${seconds}s", Modifier.weight(1f), if (seconds <= 5 && playing) Gold else Mint)
                ScoreTile("STREAK", "×$streak", Modifier.weight(1f), Violet)
            }

            BoxWithConstraints(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Panel.copy(alpha = .72f), RoundedCornerShape(28.dp)),
            ) {
                val travelX = (maxWidth - 76.dp).coerceAtLeast(0.dp)
                val travelY = (maxHeight - 76.dp).coerceAtLeast(0.dp)
                if (playing) {
                    Text(
                        text = "✦",
                        fontSize = 45.sp,
                        color = Gold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .offset(x = travelX * targetX, y = travelY * targetY)
                            .size(76.dp)
                            .shadow(24.dp, CircleShape, ambientColor = Gold, spotColor = Gold)
                            .background(Color(0xFF34304B), CircleShape)
                            .clickable(role = Role.Button, onClickLabel = "Catch star") {
                                score += if ((streak + 1) % 5 == 0) 3 else 1
                                streak += 1
                                targetX = Random.nextFloat() * .84f
                                targetY = Random.nextFloat() * .84f
                            },
                    )
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Text(if (seconds == 0) "ROUND COMPLETE" else "READY WHEN YOU ARE", color = Violet, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.6.sp)
                        Spacer(Modifier.size(12.dp))
                        Text(if (seconds == 0) "$score points" else "A tiny test of\nreflex and rhythm", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, lineHeight = 31.sp)
                        Spacer(Modifier.size(12.dp))
                        Text(if (seconds == 0) "Tap the star every five hits for a bonus." else "Tap the star as it jumps. Every fifth hit earns +3.", color = Color(0xFFAFB5CB), fontSize = 13.sp, textAlign = TextAlign.Center, lineHeight = 20.sp)
                        Spacer(Modifier.size(22.dp))
                        Button(onClick = ::startGame, shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Violet)) {
                            Text(if (seconds == 0) "Play again  →" else "Start  →", color = Night, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp))
                        }
                    }
                }
            }

            Text(
                text = if (playing) "Quick fingers. Keep the streak alive." else "30 seconds · no ads · just stars",
                color = Color(0xFF878FA9),
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun ScoreTile(label: String, value: String, modifier: Modifier, valueColor: Color) {
    Column(
        modifier = modifier.background(Panel, RoundedCornerShape(16.dp)).padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(label, color = Color(0xFF858DA7), fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Text(value, color = valueColor, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold)
    }
}
