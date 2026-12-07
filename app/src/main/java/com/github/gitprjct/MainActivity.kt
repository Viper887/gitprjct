package com.github.gitprjct

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.github.gitprjct.ui.theme.GitprjctTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GitprjctTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyPicture(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MyPicture(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.picture),
        contentDescription = "Моя картинка",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun MyPicturePreview() {
    GitprjctTheme {
        MyPicture()
    }
}