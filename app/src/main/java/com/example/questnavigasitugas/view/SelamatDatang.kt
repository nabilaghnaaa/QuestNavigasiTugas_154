package com.example.questnavigasitugas.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.questnavigasitugas.R

@Composable
fun HalamanSelamatDatang(navController: NavHostController) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = colorResource(R.color.background_light)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.selamatdatang),
                fontSize = 25.sp,
                color = colorResource(R.color.text_primary),
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(16.dp))

            Image(
                painter = painterResource(id = R.drawable.bubu),
                contentDescription = "Logo",
                modifier = Modifier.size(600.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
            }
            Text(
                text = stringResource(R.string.nama),
                fontSize = 20.sp,
                color = colorResource(R.color.text_name),
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stringResource(R.string.nim),
                fontSize = 16.sp,
                color = colorResource(R.color.text_secondary)
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { navController.navigate(Navigasi.ListPeserta.name) },
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.button_primary)),
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(stringResource(R.string.masuk), color = colorResource(R.color.white))
            }
        }
    }
}
