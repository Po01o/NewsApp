package com.example.newsapp

import android.R.attr.fontWeight
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.fontResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.models.latestNews
import com.example.newsapp.ui.theme.NewsAppTheme
import com.example.newsapp.models.news

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    noticias()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun noticias() {
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(all = 16.dp)
    ) {
        //TopBar
        Row (
            modifier = Modifier
                .padding(top = 20.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {

                },
                placeholder = {
                    Text(
                        text = "Buscar"
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "search"
                    )
                },
                modifier = Modifier
                    .weight(1f),
                shape = RoundedCornerShape(24.dp),
                singleLine = true
            )
        }
        //Opciones
        Row(
            modifier = Modifier
                .padding(all = 10.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column (
                modifier = Modifier
                    .height(50.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Noticias",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = if(true) Color.Black else Color.Gray,
                    modifier = Modifier
                        .padding(bottom = 5.dp)
                )
                Box(
                    modifier = Modifier
                        .height(6.dp)
                        .width(45.dp)
                        .background(
                            if (true) Color(0xFF654CF6)
                            else Color.Green
                        )
                ) {}
            }

            Column (
                modifier = Modifier
                    .height(50.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Eventos",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = if(false) Color.Black else Color.Gray,
                    modifier = Modifier
                        .padding(bottom = 5.dp)
                )
                Box(
                    modifier = Modifier
                        .height(6.dp)
                        .width(45.dp)
                        .background(
                            if (false) Color(0xFF654CF6)
                            else Color.Transparent
                        )
                ) {}
            }

            Column (
                modifier = Modifier
                    .height(50.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Clima",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = if(false) Color.Black else Color.Gray,
                    modifier = Modifier
                        .padding(bottom = 5.dp)
                )
                Box(
                    modifier = Modifier
                        .height(6.dp)
                        .width(45.dp)
                        .background(
                            if (false) Color(0xFF654CF6)
                            else Color.Transparent
                        )
                ) {}
            }
        }

        //Ultimas noticias
        Column {
            Text(
                text = "Ultimas noticias",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
            LazyRow (
                modifier = Modifier
                    .height(250.dp)
            ) {
                items (items = latestNews) { new ->
                    Box(
                        modifier = Modifier
                            .width(250.dp)
                            .fillMaxHeight()
                            .padding(all = 20.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF654CF6))
                    ) {
                        Column (
                            modifier = Modifier
                                .padding(all = 10.dp)
                        ) {
                            Text(
                                text = new.description,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 25.sp,
                                modifier = Modifier
                                    .padding(top = 30.dp)
                                    .padding(bottom = 10.dp)
                                    .weight(1f)
                            )
                            Text(
                                text = new.date,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        //Alrededor del mundo
        Column {
            Text(
                text = "Alrededor del mundo",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
            LazyVerticalGrid (
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
            ) {
                items(items = news) { new ->
                    Card(
                        modifier = Modifier
                            .padding(all = 10.dp)
                            .clip(RoundedCornerShape(16.dp)),
                    ) {
                        Text(
                            text = new.description,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            modifier = Modifier
                                .padding(all = 10.dp)
                        )
                    }
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)

@Composable
fun GreetingPreview() {
    NewsAppTheme {
        noticias()
    }
}