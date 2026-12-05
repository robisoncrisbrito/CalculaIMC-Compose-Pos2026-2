package br.edu.utfpr.calculaimc_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.edu.utfpr.calculaimc_compose.model.ImcViewModel
import br.edu.utfpr.calculaimc_compose.ui.theme.CalculaIMCComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculaIMCComposeTheme {

                val navController = rememberNavController()

                NavHost( navController = navController, startDestination = "home") {

                    composable(
                        "home",
                        exitTransition = {
                            slideOutHorizontally(targetOffsetX = { -it }) + fadeOut()
                        },
                        popEnterTransition = {
                            slideInHorizontally(initialOffsetX = { -it }) + fadeIn()
                        }
                    ) {



                        CalculaIMCScreen(
                            onNavigateToDeveloper = {
                                navController.navigate("developer")
                            }
                        )
                    }

                    composable("developer") {
                        DeveloperScreen()
                    }


                }


                /* Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculaIMCScreen(
                        modifier = Modifier.padding(innerPadding)
                    )*/


            }
        }
    }
}

@Composable
fun CalculaIMCScreen(
    modifier: Modifier = Modifier,
    viewModel: ImcViewModel = viewModel(),
    onNavigateToDeveloper: () -> Unit
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top=32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = viewModel.peso,
            onValueChange = { viewModel.onPesoChange(it) },
            label = { Text("Peso em Kg") },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        OutlinedTextField(
            value = viewModel.altura,
            onValueChange = { viewModel.onAlturaChange(it) },
            label = { Text("Altura em m") },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        if ( viewModel.resultado.toDouble() > 0 ) {
            PanelResult(resultado = viewModel.resultado)
        }

        PanelButtons(
            onCalcularImc = {viewModel.calcularImc()},
            onLimparTela = {viewModel.limparTela()}
        )

        Button (
            onClick = onNavigateToDeveloper,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )
        {
            Text("Sobre o desenvolvedor" )
        }


    }//fim do column
}//fim do CalculaIMCScreen

@Composable
fun PanelResult(resultado: String, modifier: Modifier = Modifier) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(MaterialTheme.colorScheme.primary),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Resultado:",
            modifier = Modifier.padding(8.dp)
        )

        Text(
            text = resultado,
            modifier = Modifier.padding(8.dp),
            style = MaterialTheme.typography.headlineLarge
        )
    }
} //fim do panelResult

@Composable
fun PanelButtons(
    onCalcularImc: () -> Unit,
    onLimparTela: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row {
        Button(
            onClick = onCalcularImc,
            modifier = Modifier
                .padding(8.dp)
                .weight(1f)
        ) {
            Text("Calcular")
        }

        Button(
            onClick = onLimparTela,
            modifier = Modifier
                .padding(8.dp)
                .weight(1f),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Text("Limpar")
        }
    }

}

@Composable
fun DeveloperScreen( modifier: Modifier = Modifier) {

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text( "Desenvolvido por: ")
        Text(
            text = "posmoveis-pb@utfpr.edu.br",
            style = MaterialTheme.typography.headlineMedium
        )
    }
}



@Preview(showBackground = true)
@Composable
fun CalculaIMCScreenPreview() {
    CalculaIMCComposeTheme {
        CalculaIMCScreen(onNavigateToDeveloper = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PanelResultPreview() {
    CalculaIMCComposeTheme {
        PanelResult(resultado = "24.50")
    }
}

@Preview(showBackground = true)
@Composable
fun PanelButtonsPreview() {
    CalculaIMCComposeTheme {
        PanelButtons(
            onCalcularImc = {},
            onLimparTela = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DeveloperScreenPreview() {
    CalculaIMCComposeTheme {
        DeveloperScreen()
    }
}