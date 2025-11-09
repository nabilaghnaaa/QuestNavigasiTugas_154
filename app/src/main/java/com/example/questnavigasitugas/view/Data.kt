package com.example.questnavigasitugas.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.questnavigasitugas.R
import com.example.questnavigasitugas.view.Navigasi


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanListPeserta(navController: NavHostController) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = colorResource(R.color.background_light)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.listdaftarpeserta),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.text_primary),
                modifier = Modifier.padding(top = 16.dp, bottom = 20.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = colorResource(R.color.white)),
                shape = RoundedCornerShape(8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = stringResource(R.string.namalengkap),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.text_primary)
                            )
                            Text(
                                text = stringResource(R.string.peserta1_nama),
                                fontSize = 14.sp
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = stringResource(R.string.jeniskelamin),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.text_primary)
                            )
                            Text(
                                text = stringResource(R.string.peserta1_jk),
                                fontSize = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = stringResource(R.string.statusperkawinan),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.text_primary)
                            )
                            Text(
                                text = stringResource(R.string.peserta1_status),
                                fontSize = 14.sp
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = stringResource(R.string.alamat),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.text_primary)
                            )
                            Text(
                                text = stringResource(R.string.peserta1_alamat),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = colorResource(R.color.white)),
                shape = RoundedCornerShape(8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = stringResource(R.string.namalengkap),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.text_primary)
                            )
                            Text(
                                text = stringResource(R.string.peserta2_nama),
                                fontSize = 14.sp
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = stringResource(R.string.jeniskelamin),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.text_primary)
                            )
                            Text(
                                text = stringResource(R.string.peserta2_jk),
                                fontSize = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = stringResource(R.string.statusperkawinan),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.text_primary)
                            )
                            Text(
                                text = stringResource(R.string.peserta2_status),
                                fontSize = 14.sp
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = stringResource(R.string.alamat),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.text_primary)
                            )
                            Text(
                                text = stringResource(R.string.peserta2_alamat),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { navController.popBackStack() },
                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.button_primary))
                ) {
                    Text(
                        text = stringResource(R.string.beranda),
                        color = colorResource(R.color.white)
                    )
                }

                Button(
                    onClick = { navController.navigate(Navigasi.Formulir.name) },
                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.button_primary))
                ) {
                    Text(
                        text = stringResource(R.string.formulir),
                        color = colorResource(R.color.white)
                    )
                }
            }
        }
    }
}
