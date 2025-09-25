package com.example.corrutinasg8_2026_1.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.corrutinasg8_2026_1.ui.theme.CorrutinasG820261Theme
import com.example.corrutinasg8_2026_1.viewmodel.MainViewModel

@Composable
fun CoroutinesApp(mainViewModel: MainViewModel, modifier: Modifier = Modifier) {
    var changeColor by remember {
        mutableStateOf(false)
    }

    Row(
        modifier = modifier.fillMaxWidth().padding(30.dp,100.dp)
        .background(Color.Blue),

    horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        ////////////1er columna/////////////
        Column(
            //modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally


        ) {

            Text("CONTADOR",  fontSize = 30.sp)

            Spacer(modifier = modifier.height(10.dp))

            Text(text = "Contador 1:")
            Text("(1-5)",  fontSize = 10.sp)

            Spacer(modifier = modifier.height(10.dp))

            Text(text = "Contador 2:")
            Text("(1-10)",  fontSize = 10.sp)

            Spacer(modifier = modifier.height(5.dp))

            Button(
                onClick = { mainViewModel.fetchData() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
            ) {
                Text("Iniciar")
            }
            Button(onClick = { mainViewModel.detener() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            )
            {
                Text("Detener")
            }
            ////////////1er columna/////////////

        }
            ////////////2da columna/////////////
            Column(
                //modifier = modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("")

                Spacer(modifier = modifier.height(10.dp))

                Text(text = "${mainViewModel.countTime} [s]",fontSize = 30.sp)

                Spacer(modifier = modifier.height(10.dp))

                Text(text = "${mainViewModel.countTime2} [s]",fontSize = 30.sp)

                Spacer(modifier = modifier.height(40.dp))

                Button(onClick = { mainViewModel.reinicio() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Yellow)

                )
                {
                    Text("Reiniciar")
                }
            }
            ////////////2da columna/////////////
        }


}
/*@Preview(showBackground = false)
@Composable

fun CoroutinesAppPreview(){
    CorrutinasG820261Theme{
        CoroutinesApp()
    }
}
*/