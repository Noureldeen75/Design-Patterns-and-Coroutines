package com.example.architechturestartercode

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.architechturestartercode.presentation.allmovies.view.AllMoviesActivity
import com.example.architechturestartercode.presentation.favmovies.view.FavActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen(
                    onGetAllMoviesClick = {
                        startActivity(Intent(this, AllMoviesActivity::class.java))
                    },
                    onGetFavMoviesClick = {
                        startActivity(Intent(this, FavActivity::class.java))
                    },
                    onExitClick = { finish() }
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    onGetAllMoviesClick: () -> Unit,
    onGetFavMoviesClick: () -> Unit,
    onExitClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.weight(1f))
            Image(
                painter = painterResource(id = R.drawable.android_big_img),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(3f)
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(28.dp))
                Button(
                    onClick = onGetAllMoviesClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.Green))
                ) {
                    Text(text = stringResource(id = R.string.get_all_movies), fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(28.dp))
                Button(
                    onClick = onGetFavMoviesClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.Green))
                ) {
                    Text(text = stringResource(id = R.string.get_fav_movies), fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(28.dp))
                Button(
                    onClick = onExitClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.Green))
                ) {
                    Text(text = stringResource(id = R.string.exit), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
