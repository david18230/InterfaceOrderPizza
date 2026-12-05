package com.example.firstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstapp.ui.theme.FirstAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FirstAppTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
//    var checked by remember { mutableStateOf(false) }
//
//    Column(
//        modifier = Modifier.padding(40.dp)
//    ) {
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Checkbox(
//                checked = checked,
//                onCheckedChange = {
//                    checked = it
//                }
//            )
//            Text("Нажми на меня")
//        }
//    }
//    var selected by remember { mutableStateOf(false) }
//    Column(
//        modifier = Modifier.fillMaxWidth(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.SpaceBetween
//    ) {
//        Text("Уведомления")
//        Switch(
//            checked = selected,
//            onCheckedChange = {selected=it}
//        )
//    }
//    if(selected){
//        Text("Уведомления включены")
//    }else{
//        Text("")
//    }
//    var volume by remember { mutableFloatStateOf(50f) }
//    Column(
//        modifier = Modifier.fillMaxWidth(),
//
//    ) {
//        Text("Громкость: ${volume.toInt()}%")
//        Slider(
//            value = volume,
//            onValueChange = {
//                volume = it
//            },
//            valueRange = 0f..100f, steps = 9,
//            onValueChangeFinished = {
//                println("Громкость установлена: $volume")
//            }
//        )
//    }
//    var expanded by remember { mutableStateOf(false) }
//    var selected by remember { mutableStateOf("Выбери город: ") }
//    var cities = listOf(
//        "Краснодар",
//        "Сочи",
//        "Москва",
//        "Уфа"
//    )
//    Box(
//        modifier = Modifier.padding(20.dp)
//    ) {
//        Button(
//            onClick = {
//                expanded = true
//            }
//        ) {
//            Text(selected)
//        }
//        DropdownMenu(
//            expanded = expanded,
//            onDismissRequest = {
//                expanded =false
//            }
//        ) {
//            for(city in cities){
//                DropdownMenuItem(
//                    text = {Text(city)},
//                    onClick = {
//                        selected = city
//                        expanded = false
//                    }
//                )
//            }
//        }
//    }
//    ExposedDropdownMenuBox(
//        expanded = expanded,
//        onExpandedChange = {expanded=it}
//    ) {
//        OutlinedTextField(
//            state = selected,
//
//            readOnly = true,
//            label = {Text("Город")},
//            trailingIcon = {
//                TrailingIcon(
//                    expanded = expanded
//                )
//            },
//
//        )
//    }
    var name by remember { mutableStateOf("") }
    var size by remember { mutableStateOf("Средняя") }
    var cheese by remember { mutableStateOf(false) }
    var mushrooms by remember { mutableStateOf(false) }
    var bacon by remember { mutableStateOf(false) }
    var delivery by remember { mutableStateOf(false) }
    var amount by remember { mutableStateOf(1f) }
    var expanded by remember { mutableStateOf(false) }
    var selectedPayment by remember { mutableStateOf("Картой") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(40.dp)

    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Red)
                .padding(16.dp)
        ) {
            Text(
                text = "Pizza House",
                color = Color.White,
                fontSize = 40.sp
            )
            Text(
                text = "Собери свою пиццу",
                color = Color.White,
                fontWeight = FontWeight.W300
            )
        }


        Column(modifier = Modifier.padding(16.dp)) {
            Text("Имя клиента", fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                },
                placeholder = { Text("Введите имя") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)

            )
        }
        Column() {
            Text("Размер пиццы", fontWeight = FontWeight.Bold)
            Row() {
                RadioButton(
                    selected = (size == "Маленькая"),
                    onClick = { size = "Маленькая" }
                )
                Text(
                    "Маленькая", Modifier
                        .padding(9.dp)
                        .weight(1f)
                )
                Text("400 Р")
            }
            Row() {
                RadioButton(
                    selected = (size == "Средняя"),
                    onClick = { size = "Средняя" }
                )
                Text("Средняя", Modifier.weight(1f))
                Text("600 Р")
            }
            Row() {
                RadioButton(
                    selected = (size == "Большая"),
                    onClick = { size = "Большая" }
                )
                Text("Большая", Modifier.weight(1f))
                Text("800 Р")
            }
        }
        Column() {
            Text("Дополнительные ингредиенты", fontWeight = FontWeight.Bold)
            Row() {
                Checkbox(
                    checked = cheese,
                    onCheckedChange = { cheese = it }
                )
                Text("Сыр", Modifier
                    .padding(8.dp)
                    .weight(1f))
                Text("+100 P", Modifier.padding(8.dp))
            }
            Row() {
                Checkbox(
                    checked = mushrooms,
                    onCheckedChange = { mushrooms = it }
                )
                Text("Грибы", Modifier
                    .padding(8.dp)
                    .weight(1f))
                Text("+80 P", Modifier.padding(8.dp))
            }
            Row() {
                Checkbox(
                    checked = bacon,
                    onCheckedChange = { bacon = it }
                )
                Text("Бекон", Modifier
                    .padding(8.dp)
                    .weight(1f))
                Text("+150 P", Modifier.padding(8.dp))
            }
        }
        Column() {
            Text("Доставка", fontWeight = FontWeight.Bold)
            Row(
                modifier = Modifier.fillMaxWidth(),

                ) {
                Text(
                    "Дополнительно 200 Р", Modifier
                        .padding(8.dp)
                        .weight(1f)
                        .fillMaxWidth()
                )
                Switch(
                    checked = delivery,
                    onCheckedChange = { delivery = it }
                )
            }

            Column() {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Количество", fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        "${amount.toInt()} шт", color = Color.Red,
                        fontWeight = FontWeight.Bold
                    )
                }
                Slider(
                    value = amount,
                    onValueChange = { amount = it },
                    valueRange = 1f..10f,
                    onValueChangeFinished = {
                        println("Установлено количество: $amount")
                    }
                )

                Column() {
                    Text("Способ оплаты", fontWeight = FontWeight.Bold)

                    // Список вариантов
                    val payments = listOf("Картой", "Наличными", "СБП")

                    // Box нужен, чтобы меню открывалось ровно под кнопкой
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        // Кнопка, которая выглядит как поле ввода
                        OutlinedButton(
                            onClick = { expanded = true },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            // Текст прижимаем влево, а стрелочку вправо
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(selectedPayment, color = Color.Black)
                                Text("⌄", color = Color.Gray)
                            }
                        }

                        // Само выпадающее меню
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                            modifier = Modifier.fillMaxWidth(0.9f) // Чтобы меню было чуть уже кнопки
                        ) {
                            // Цикл для создания пунктов меню
                            for (payment in payments) {
                                DropdownMenuItem(
                                    text = { Text(payment) },
                                    onClick = {
                                        selectedPayment = payment
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

//    var selected by remember { mutableStateOf("Выбери город: ") }
//    var cities = listOf(
//        "Краснодар",
//        "Сочи",
//        "Москва",
//        "Уфа"
//    )
//    Box(
//        modifier = Modifier.padding(20.dp)
//    ) {
//        Button(
//            onClick = {
//                expanded = true
//            }
//        ) {
//            Text(selected)
//        }
//        DropdownMenu(
//            expanded = expanded,
//            onDismissRequest = {
//                expanded =false
//            }
//        ) {
//            for(city in cities){
//                DropdownMenuItem(
//                    text = {Text(city)},
//                    onClick = {
//                        selected = city
//                        expanded = false
//                    }
//                )
//            }
//        }
//    }
//    ExposedDropdownMenuBox(
//        expanded = expanded,
//        onExpandedChange = {expanded=it}
//    ) {
//        OutlinedTextField(
//            state = selected,
//
//            readOnly = true,
//            label = {Text("Город")},
//            trailingIcon = {
//                TrailingIcon(
//                    expanded = expanded
//                )
//            },
//
//        )
            }}}}

            @Preview(showBackground = true)
            @Composable
            fun MainScreenPreview() {
                FirstAppTheme {
                    MainScreen()
                }
            }
