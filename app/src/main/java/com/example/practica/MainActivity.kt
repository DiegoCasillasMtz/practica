package com.example.practica

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practica.ui.theme.PracticaTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticaTheme {
                var expanded by remember { mutableStateOf(false) }
                var langExpanded by remember { mutableStateOf(false) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(stringResource(id = R.string.app_name))
                            },
                            navigationIcon = {
                                IconButton(onClick = { Log.d("CicloVida", "Menu lateral") }) {
                                    Icon(
                                        imageVector = Icons.Default.Menu,
                                        contentDescription = stringResource(id = R.string.nav_desc)
                                    )
                                }
                            },
                            actions = {
                                // 1. Intent: Llamada
                                IconButton(onClick = {
                                    val intent = Intent(Intent.ACTION_DIAL).apply {
                                        data = Uri.parse("tel:4495665479")
                                    }
                                    startActivity(intent)
                                }) {
                                    Icon(Icons.Default.Call, contentDescription = stringResource(id = R.string.call_desc))
                                }

                                // 2. Intent: SMS (Favoritos)
                                IconButton(onClick = {
                                    val intent = Intent(Intent.ACTION_SENDTO).apply {
                                        data = Uri.parse("smsto:4495665479")
                                        putExtra("sms_body", "Hola Diego, mandame 500 pesos para un carton.")
                                    }
                                    startActivity(intent)
                                }) {
                                    Icon(Icons.Default.Favorite, contentDescription = stringResource(id = R.string.sms_desc))
                                }

                                // Menú de Idiomas
                                Box {
                                    IconButton(onClick = { langExpanded = true }) {
                                        // Usamos Icons.Default.Info si Language no se reconoce
                                        Icon(Icons.Default.Info, contentDescription = "Idiomas")
                                    }
                                    DropdownMenu(
                                        expanded = langExpanded,
                                        onDismissRequest = { langExpanded = false }
                                    ) {
                                        DropdownMenuItem(
                                            leadingIcon = { Icon(Icons.Default.Settings, null) },
                                            text = { Text(stringResource(id = R.string.lang_es)) },
                                            onClick = { langExpanded = false; setLocale(this@MainActivity, "es") }
                                        )
                                        DropdownMenuItem(
                                            leadingIcon = { Icon(Icons.Default.Settings, null) },
                                            text = { Text(stringResource(id = R.string.lang_en)) },
                                            onClick = { langExpanded = false; setLocale(this@MainActivity, "en") }
                                        )
                                        DropdownMenuItem(
                                            leadingIcon = { Icon(Icons.Default.Settings, null) },
                                            text = { Text(stringResource(id = R.string.lang_fr)) },
                                            onClick = { langExpanded = false; setLocale(this@MainActivity, "fr") }
                                        )
                                    }
                                }

                                // Menú de Opciones (Requisitos: 5 items, 2 divisores, icons)
                                Box {
                                    IconButton(onClick = { expanded = true }) {
                                        Icon(Icons.Default.MoreVert, contentDescription = stringResource(id = R.string.menu_options))
                                    }
                                    DropdownMenu(
                                        expanded = expanded,
                                        onDismissRequest = { expanded = false }
                                    ) {
                                        // 3. Intent: Navegador
                                        DropdownMenuItem(
                                            leadingIcon = { Icon(Icons.Default.Home, null) },
                                            trailingIcon = { Icon(Icons.AutoMirrored.Filled.ArrowForward, null) },
                                            text = { Text(stringResource(id = R.string.menu_web)) },
                                            onClick = {
                                                expanded = false
                                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
                                                startActivity(intent)
                                            }
                                        )
                                        HorizontalDivider()
                                        
                                        // 4. Intent: Mapa
                                        DropdownMenuItem(
                                            leadingIcon = { Icon(Icons.Default.Place, null) },
                                            text = { Text(stringResource(id = R.string.menu_map)) },
                                            onClick = {
                                                expanded = false
                                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=Aguascalientes"))
                                                startActivity(intent)
                                            }
                                        )

                                        // 5. Intent: Correo
                                        DropdownMenuItem(
                                            leadingIcon = { Icon(Icons.Default.Email, null) },
                                            text = { Text(stringResource(id = R.string.menu_email)) },
                                            onClick = {
                                                expanded = false
                                                val intent = Intent(Intent.ACTION_SENDTO).apply {
                                                    data = Uri.parse("mailto:correo@ejemplo.com")
                                                    putExtra(Intent.EXTRA_SUBJECT, "Asunto")
                                                }
                                                startActivity(intent)
                                            }
                                        )
                                        HorizontalDivider()

                                        DropdownMenuItem(
                                            leadingIcon = { Icon(Icons.Default.Settings, null) },
                                            text = { Text(stringResource(id = R.string.menu_settings)) },
                                            onClick = { expanded = false }
                                        )
                                        
                                        DropdownMenuItem(
                                            leadingIcon = { Icon(Icons.Default.Share, null) },
                                            trailingIcon = { Icon(Icons.Default.Share, null) },
                                            text = { Text(stringResource(id = R.string.menu_share)) },
                                            onClick = { expanded = false }
                                        )
                                    }
                                }
                            },
                            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                containerColor = MaterialTheme.colorScheme.background
                            )
                        )
                    }
                ) { innerPadding ->
                    PantallaPrincipal(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        Log.d("CicloVida", "onCreate ejecutado")
    }

    private fun setLocale(context: Context, languageCode: String) {
        val locale = Locale.Builder().setLanguage(languageCode).build()
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        @Suppress("DEPRECATION")
        context.resources.updateConfiguration(config, context.resources.displayMetrics)
        val refresh = Intent(context, MainActivity::class.java)
        refresh.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(refresh)
        finish()
    }

    override fun onStart() { super.onStart(); Log.d("CicloVida", "onStart") }
    override fun onRestart() { super.onRestart(); Log.d("CicloVida", "onRestart") }
    override fun onResume() { super.onResume(); Log.d("CicloVida", "onResume") }
    override fun onPause() { super.onPause(); Log.d("CicloVida", "onPause") }
    override fun onStop() { super.onStop(); Log.d("CicloVida", "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d("CicloVida", "onDestroy") }
}

@Composable
fun PantallaPrincipal(modifier: Modifier = Modifier) {
    var contador4 by remember { mutableIntStateOf(0) }
    val imagenesCarrusel = listOf(R.drawable.imagen2, R.drawable.imagen3, R.drawable.imagen2, R.drawable.imagen3)

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = R.drawable.imagen),
                    contentDescription = null,
                    modifier = Modifier.size(200.dp).clickable { contador4++ },
                    contentScale = ContentScale.Fit
                )
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 8.dp)) {
                    Icon(Icons.Default.Favorite, null, tint = Color.Red, modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "$contador4", fontSize = 22.sp)
                }
            }
        }
        item { Text(stringResource(id = R.string.welcome_message), fontSize = 24.sp, style = MaterialTheme.typography.titleLarge) }
        item { Card(modifier = Modifier.fillMaxWidth()) { Text(stringResource(id = R.string.long_test_text), modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.bodySmall) } }
        item {
            Box(modifier = Modifier.fillMaxWidth().height(180.dp), contentAlignment = Alignment.Center) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(horizontal = 16.dp)) {
                    items(imagenesCarrusel) { imgRes ->
                        Card(modifier = Modifier.fillMaxHeight()) {
                            Image(painter = painterResource(id = imgRes), contentDescription = null, modifier = Modifier.fillMaxHeight().wrapContentWidth(), contentScale = ContentScale.Fit)
                        }
                    }
                }
            }
        }
        item { Text(stringResource(id = R.string.developer_name), fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary) }
    }
}
