
package com.example.cerros_tour_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cerros_tour_app.ui.data.local.ReservationEntity

private val ReservationsPurple = Color(0xFF7050A5)
private val ReservationsLightPurple = Color(0xFFEDE7F5)
private val ReservationsInk = Color(0xFF30283A)
private val ReservationsMuted = Color(0xFF81788C)
private val ReservationsBackground = Color(0xFFFAF8FC)

@Composable
fun ActiveReservationsScreen(
    reservations: List<ReservationEntity>,
    onNewBooking: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ReservationsBackground)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .background(ReservationsPurple)
                .padding(horizontal = 22.dp, vertical = 25.dp)
        ) {
            Text(
                "CERROS TOUR",
                color = Color(0xFFE5D9F2),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(13.dp))

            Text(
                "Mis reservas",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Organiza y consulta tus próximas aventuras",
                color = Color(0xFFE9E1F2),
                fontSize = 12.sp
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Mis recorridos",
                    color = ReservationsInk,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.weight(1f))

                Surface(
                    color = ReservationsLightPurple,
                    shape = RoundedCornerShape(30.dp)
                ) {
                    Text(
                        "${reservations.size} RESERVAS",
                        color = ReservationsPurple,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 7.dp
                        )
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            if (reservations.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 45.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "⛰",
                        fontSize = 42.sp
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        "Todavía no tienes reservas",
                        color = ReservationsInk,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "Cuando reserves un recorrido, aparecerá aquí.",
                        color = ReservationsMuted,
                        fontSize = 12.sp
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(13.dp)
                ) {
                    items(
                        items = reservations,
                        key = { it.id }
                    ) { reservation ->
                        ReservationCard(reservation)
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            Button(
                onClick = onNewBooking,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(51.dp),
                shape = RoundedCornerShape(13.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ReservationsPurple
                )
            ) {
                Text(
                    "＋  Crear nueva reserva",
                    fontWeight = FontWeight.Bold
                )
            }

            TextButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Volver",
                    color = ReservationsPurple
                )
            }
        }
    }
}

@Composable
private fun ReservationCard(reservation: ReservationEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(17.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(15.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(47.dp)
                        .background(
                            ReservationsLightPurple,
                            RoundedCornerShape(13.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🌄", fontSize = 25.sp)
                }

                Spacer(Modifier.width(11.dp))

                Column(Modifier.weight(1f)) {
                    Text(
                        reservation.tourName,
                        color = ReservationsInk,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "Cerros Orientales · Bogotá",
                        color = ReservationsMuted,
                        fontSize = 10.sp
                    )
                }

                Surface(
                    color = ReservationsLightPurple,
                    shape = RoundedCornerShape(30.dp)
                ) {
                    Text(
                        reservation.status.uppercase(),
                        color = ReservationsPurple,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(
                            horizontal = 8.dp,
                            vertical = 6.dp
                        )
                    )
                }
            }

            HorizontalDivider(
                Modifier.padding(vertical = 13.dp),
                color = Color(0xFFE9E4EF)
            )

            Text(
                "▦  ${reservation.date}",
                color = ReservationsInk,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(7.dp))

            Row {
                Text(
                    "◷  ${reservation.time}",
                    color = ReservationsMuted,
                    fontSize = 11.sp
                )

                Spacer(Modifier.width(18.dp))

                Text(
                    "♙  ${reservation.participants} personas",
                    color = ReservationsMuted,
                    fontSize = 11.sp
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Total:",
                    color = ReservationsPurple,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.width(5.dp))

                Text(
                    "$${reservation.totalPrice.toLong()}",
                    color = ReservationsPurple,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
