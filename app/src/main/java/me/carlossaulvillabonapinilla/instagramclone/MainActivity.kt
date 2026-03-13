package me.carlossaulvillabonapinilla.instagramclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import me.carlossaulvillabonapinilla.instagramclone.ui.screens.FeedScreen
import me.carlossaulvillabonapinilla.instagramclone.ui.theme.InstagramCloneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InstagramCloneTheme {
                FeedScreen()
            }
        }
    }
}