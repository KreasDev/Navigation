package com.kreas.navigation

import android.R.attr.contentDescription
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kreas.navigation.ui.theme.NavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App()
        }
    }
}

class Screen(
    val route: String,
    val title: String,
    val body: String
)

val screens = listOf(
    Screen("First", "First Title", "First Body"),
    Screen("Second", "Second Title", "Second Body"),
    Screen("Third", "Third Title", "Third Body"),
    Screen("Last", "Last Title", "Last Body")
)

@Composable
fun App(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = screens.first().route
    ) {
        screens.forEachIndexed { index, screen ->
            composable(screen.route) {
                DefaultScreen(
                screen.title,
                screen.body,
                onBack = {
                    if (index > 0) {
                        navController.navigate(
                            screens[index - 1].route
                        ) { launchSingleTop = true }
                    }else{
                        navController.navigate(
                            screens[screens.lastIndex].route
                        )
                    }
                },
                onForward = {
                    if(index < screens.lastIndex){
                        navController.navigate(
                            screens[index + 1].route
                        ) { launchSingleTop = true }
                    }else{
                        navController.navigate(
                            screens[0].route
                        ) {launchSingleTop = true}
                    }
                }
                )
            }
        }
    }
}


@Composable
fun DefaultScreen(title : String,
                  body: String,
                  onBack: () -> Unit = { },
                  onForward: () -> Unit = { }
){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceAround,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            title,
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            body,
            style = MaterialTheme.typography.bodyMedium
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Arrow(
                Icons.AutoMirrored.Filled.ArrowBack,
                "Back",
                onClick = onBack
            )
            Arrow(
                Icons.AutoMirrored.Filled.ArrowForward,
                "Forward",
                onClick = onForward
            )
        }
    }
}
@Composable
fun Arrow(icon: ImageVector,
          description:String,
          onClick : () -> Unit){
    Button(
        onClick = onClick
    ) {
        Icon(icon,
            description,
            modifier = Modifier
                .clip(CircleShape)
                .size(48.dp)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun DefaultScreenPreview() {
    NavigationTheme {
        App()
    }
}


