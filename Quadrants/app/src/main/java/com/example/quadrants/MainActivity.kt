package com.example.quadrants

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quadrants.ui.theme.QuadrantsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuadrantsTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainPage()
                }
            }
        }
    }
}

@Composable
fun Quadrant(title: String, imageId: Int, backgroundColor: Color, modifier:Modifier=Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = imageId),
            contentDescription = null,
            modifier = Modifier.size(200.dp)

        )
        Text(
            text = title,
            modifier = Modifier.padding(bottom = 16.dp),
            fontWeight = FontWeight.Bold
        )
    }
}



@Composable
fun MainPage(modifier: Modifier = Modifier) {
    Column {
        Row(modifier = Modifier.weight(1f))
        {
            Quadrant(
                title = stringResource(R.string.first_planet),
                imageId = R.drawable.sun,
                backgroundColor = Color(0xB9C5622D),
                modifier = Modifier.weight(1f)
            )

            Quadrant(
                title = stringResource(R.string.third_planet),
                imageId = R.drawable.mars,
                backgroundColor = Color(0xBED3312C),
                modifier = Modifier.weight(1f)
            )
        }

        Row(modifier = Modifier.weight(1f))
        {
            Quadrant(
                title = stringResource(R.string.second_planet),
                imageId = R.drawable.jupiter,
                backgroundColor = Color(0xFFFF9470),
                modifier = Modifier.weight(1f)
            )
            Quadrant(
                title = stringResource(R.string.fourth_planet),
                imageId = R.drawable.saturn,
                backgroundColor = Color(0xFFC56648),
                modifier = Modifier.weight(1f)
            )
        }
        Row(modifier = Modifier.weight(1f))
        {
            Quadrant(
                title = stringResource(R.string.fifth_planet),
                imageId = R.drawable.moon,
                backgroundColor = Color(0xFFB2ACAC),
                modifier = Modifier.weight(1f)
            )
            Quadrant(
                title = stringResource(R.string.sixth_planet),
                imageId = R.drawable.mercury,
                backgroundColor = Color(0xFF6B6363),
                modifier = Modifier.weight(1f)
            )
        }
    }
}




@Preview(showBackground = true)
@Composable
fun QuadrantsPreview() {
    QuadrantsTheme {
        MainPage()
    }
}