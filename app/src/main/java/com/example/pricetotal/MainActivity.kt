package com.example.pricetotal

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pricetotal.ui.theme.PriceTotalTheme
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PriceTotalTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PriceTotal(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PriceTotal(modifier: Modifier = Modifier, totalViewModel: TotalViewModel = viewModel()) {
    if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT) {
        PriceTotalPortrait(modifier, totalViewModel)
    }
    else {
        PriceTotalLandscape(modifier, totalViewModel)
    }
}

@Composable
fun PriceTotalPortrait(modifier: Modifier = Modifier, totalViewModel: TotalViewModel) {

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(
            text = "Enter the price of each item:",
            textAlign = TextAlign.Center,
            fontSize = 60.sp,
            lineHeight = 60.sp,
            color = Color(0xff0090ff),
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ){
            Text(
                modifier = Modifier.padding(5.dp),
                text = "Item #1",
                fontSize = 30.sp,
                lineHeight = 30.sp,
            )
            TextField(
                modifier = Modifier.padding(5.dp),
                value = totalViewModel.price1,
                onValueChange = { totalViewModel.price1 = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ){
            Text(
                modifier = Modifier.padding(5.dp),
                text = "Item #2",
                fontSize = 30.sp,
                lineHeight = 30.sp,
            )
            TextField(
                modifier = Modifier.padding(5.dp),
                value = totalViewModel.price2,
                onValueChange = { totalViewModel.price2 = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ){
            Text(
                modifier = Modifier.padding(5.dp),
                text = "Item #3",
                fontSize = 30.sp,
                lineHeight = 30.sp,
            )
            TextField(
                modifier = Modifier.padding(5.dp),
                value = totalViewModel.price3,
                onValueChange = { totalViewModel.price3 = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "Subtotal: ",
                textAlign = TextAlign.Left,
                fontSize = 30.sp,
                modifier = Modifier.padding(5.dp),
            )
            Text(
                text = String.format("$%.2f", totalViewModel.subtotal),
                fontSize = 30.sp,
                textAlign = TextAlign.Right
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "Tax (6%): ",
                textAlign = TextAlign.Left,
                fontSize = 30.sp,
                //modifier = Modifier.padding(5.dp),
            )
            Text(
                text = String.format("$%.2f",totalViewModel.tax),
                fontSize = 30.sp,
                textAlign = TextAlign.Right
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "Total: ",
                textAlign = TextAlign.Left,
                fontSize = 30.sp,
                modifier = Modifier.padding(5.dp),
            )
            Text(
                text = String.format("$%.2f",totalViewModel.total),
                fontSize = 30.sp,
                textAlign = TextAlign.Right
            )
        }
        Button(
            onClick = {
                totalViewModel.subtotal = totalViewModel.price1.toDouble() +
                        totalViewModel.price2.toDouble() + totalViewModel.price3.toDouble()
                totalViewModel.tax = totalViewModel.subtotal * 0.06
                totalViewModel.total = totalViewModel.subtotal + totalViewModel.tax
            }
        ) {
            Text("Compute")
            Color(0xff0090ff)
        }
    }
}

@Composable
fun PriceTotalLandscape(modifier: Modifier = Modifier, totalViewModel: TotalViewModel) {

    Row(
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.fillMaxHeight()
        ) {
            Text(
                text = "Enter the price of each item:",
                textAlign = TextAlign.Left,
                fontSize = 38.sp,
                lineHeight = 60.sp,
                color = Color(0xff0090ff),
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ){
                Text(
                    modifier = Modifier.padding(5.dp),
                    text = "Item #1",
                    fontSize = 30.sp,
                    lineHeight = 30.sp,
                )
                TextField(
                    modifier = Modifier.padding(5.dp),
                    value = totalViewModel.price1,
                    onValueChange = { totalViewModel.price1 = it },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ){
                Text(
                    modifier = Modifier.padding(5.dp),
                    text = "Item #2",
                    fontSize = 30.sp,
                    lineHeight = 30.sp,
                )
                TextField(
                    modifier = Modifier.padding(5.dp),
                    value = totalViewModel.price2,
                    onValueChange = { totalViewModel.price2 = it },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ){
                Text(
                    modifier = Modifier.padding(5.dp),
                    text = "Item #3",
                    fontSize = 30.sp,
                    lineHeight = 30.sp,
                )
                TextField(
                    modifier = Modifier.padding(5.dp),
                    value = totalViewModel.price3,
                    onValueChange = { totalViewModel.price3 = it },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
            }
        }
        Column(
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "Subtotal: ",
                    textAlign = TextAlign.Left,
                    fontSize = 30.sp,
                    modifier = Modifier.padding(5.dp),
                )
                Text(
                    text = String.format("$%.2f", totalViewModel.subtotal),
                    fontSize = 30.sp,
                    textAlign = TextAlign.Right
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "Tax (6%): ",
                    textAlign = TextAlign.Left,
                    fontSize = 30.sp,
                    //modifier = Modifier.padding(5.dp),
                )
                Text(
                    text = String.format("$%.2f",totalViewModel.tax),
                    fontSize = 30.sp,
                    textAlign = TextAlign.Right
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "Total: ",
                    textAlign = TextAlign.Left,
                    fontSize = 30.sp,
                    modifier = Modifier.padding(5.dp),
                )
                Text(
                    text = String.format("$%.2f",totalViewModel.total),
                    fontSize = 30.sp,
                    textAlign = TextAlign.Right
                )
            }
            Button(
                onClick = {
                    totalViewModel.subtotal = totalViewModel.price1.toDouble() +
                            totalViewModel.price2.toDouble() + totalViewModel.price3.toDouble()
                    totalViewModel.tax = totalViewModel.subtotal * 0.06
                    totalViewModel.total = totalViewModel.subtotal + totalViewModel.tax
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Compute")
                Color(0xff0090ff)
            }
        }
    }
}