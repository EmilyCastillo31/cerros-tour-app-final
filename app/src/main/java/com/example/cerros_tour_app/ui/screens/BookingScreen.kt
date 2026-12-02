
package com.example.cerros_tour_app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cerros_tour_app.data.Tour

private val BookingPurple = Color(0xFF7050A5)
private val BookingLightPurple = Color(0xFFEDE7F5)
private val BookingInk = Color(0xFF30283A)
private val BookingMuted = Color(0xFF81788C)
private val BookingBackground = Color(0xFFFAF8FC)

@Composable
fun BookingScreen(
    tour: Tour,
    onContinue: (ReservationForm) -> Unit,
    onViewReservations: () -> Unit
) {
    var selectedDate by remember { mutableStateOf("Sáb, 5 Dic") }
    var selectedTime by remember { mutableStateOf("8:00 a. m.") }
    var people by remember { mutableIntStateOf(2) }

    val pricePerPerson = 35000.0
    val totalPrice = pricePerPerson * people

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BookingBackground)
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(BookingPurple)
                .padding(horizontal = 22.dp, vertical = 24.dp)
        ) {
            Text(
                "CERROS TOUR",
                color = Color(0xFFE5D9F2),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "Planea tu próxima\naventura",
                color = Color.White,
                fontSize = 29.sp,
                lineHeight = 35.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(7.dp))

            Text(
                "Reserva tu recorrido por los cerros orientales",
                color = Color(0xFFE9E1F2),
                fontSize = 13.sp
            )
        }

        Column(
            modifier = Modifier.padding(
                horizontal = 20.dp,
                vertical = 20.dp
            )
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Nueva reserva",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = BookingInk
                )

                Spacer(Modifier.weight(1f))

                Surface(
                    color = BookingLightPurple,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        "PASO 1 DE 2",
                        modifier = Modifier.padding(
                            horizontal = 11.dp,
                            vertical = 7.dp
                        ),
                        color = BookingPurple,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(15.dp))

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(125.dp)
                            .background(
                                BookingLightPurple,
                                RoundedCornerShape(13.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🌄", fontSize = 39.sp)
                            Text(
                                "CERROS ORIENTALES · BOGOTÁ",
                                color = BookingPurple,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                        }
                    }

                    Spacer(Modifier.height(13.dp))

                    Text(
                        tour.name,
                        color = BookingInk,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        tour.description,
                        color = BookingMuted,
                        fontSize = 12.sp
                    )

                    Spacer(Modifier.height(10.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("◷  3 horas", color = BookingMuted, fontSize = 12.sp)
                        Spacer(Modifier.width(16.dp))
                        Text("♧  Nivel moderado", color = BookingMuted, fontSize = 12.sp)
                    }
                }
            }

            Spacer(Modifier.height(22.dp))

            SectionTitle(
                "Selecciona una fecha",
                "Elige el día de tu recorrido"
            )

            Spacer(Modifier.height(11.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    "Vie, 4 Dic",
                    "Sáb, 5 Dic",
                    "Dom, 6 Dic"
                ).forEach { date ->
                    ChoiceChip(
                        text = date,
                        selected = selectedDate == date,
                        modifier = Modifier.weight(1f)
                    ) {
                        selectedDate = date
                    }
                }
            }

            Spacer(Modifier.height(21.dp))

            SectionTitle("Hora de inicio", "Horarios disponibles")

            Spacer(Modifier.height(11.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                listOf("8:00 a. m.", "10:00 a. m.", "2:00 p. m.").forEach { time ->
                    ChoiceChip(
                        text = time,
                        selected = selectedTime == time,
                        modifier = Modifier.weight(1f)
                    ) {
                        selectedTime = time
                    }
                }
            }

            Spacer(Modifier.height(21.dp))

            SectionTitle(
                "Número de personas",
                "¿Cuántas personas asistirán?"
            )

            Spacer(Modifier.height(11.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(13.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Participantes",
                            color = BookingInk,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )

                        Text(
                            "Adultos",
                            color = BookingMuted,
                            fontSize = 12.sp
                        )
                    }

                    RoundControl("−", enabled = people > 1) {
                        if (people > 1) people--
                    }

                    Text(
                        "$people",
                        modifier = Modifier.width(38.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        color = BookingInk,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )

                    RoundControl("+", enabled = people < 12) {
                        if (people < 12) people++
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = BookingLightPurple
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Total estimado",
                            color = BookingPurple,
                            fontSize = 12.sp
                        )

                        Text(
                            "$${totalPrice.toLong()}",
                            color = BookingPurple,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        "$35.000 / persona",
                        color = BookingPurple,
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            Button(
                onClick = {
                    onContinue(
                        ReservationForm(
                            tourId = tour.id,
                            tourName = tour.name,
                            date = selectedDate,
                            time = selectedTime,
                            participants = people,
                            pricePerPerson = pricePerPerson
                        )
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BookingPurple
                )
            ) {
                Text(
                    "Continuar con la reserva  →",
                    fontWeight = FontWeight.Bold
                )
            }

            TextButton(
                onClick = onViewReservations,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Ver mis reservas",
                    color = BookingPurple,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Text(
                "* Pantalla demostrativa. No se realiza ningún cobro.",
                color = BookingMuted,
                fontSize = 10.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 18.dp)
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Text(
        title,
        color = BookingInk,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold
    )

    Text(
        subtitle,
        color = BookingMuted,
        fontSize = 11.sp
    )
}

@Composable
private fun ChoiceChip(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(43.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(11.dp),
        color = if (selected) BookingPurple else Color.White,
        border = if (selected) null else BorderStroke(
            1.dp,
            Color(0xFFE5DFEB)
        )
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text,
                color = if (selected) Color.White else BookingInk,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun RoundControl(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .size(34.dp)
            .clickable(enabled = enabled) { onClick() },
        shape = CircleShape,
        color = if (enabled) BookingLightPurple else Color(0xFFF1EEF4)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                label,
                color = if (enabled) BookingPurple else BookingMuted,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
