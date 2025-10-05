package com.example.samplenativeandroid

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.samplenativeandroid.ui.theme.SampleNativeAndroidTheme
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineCache
import io.flutter.embedding.engine.dart.DartExecutor


class MainActivity : ComponentActivity() {
    private lateinit var flutterEngine: FlutterEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Pre-warm FlutterEngine
        flutterEngine = FlutterEngine(this)


        // Start executing Dart code
        flutterEngine.dartExecutor.executeDartEntrypoint(
            DartExecutor.DartEntrypoint.createDefault()
        )

        // Cache the engine with a key "my_engine_id"
        FlutterEngineCache.getInstance().put("my_engine_id", flutterEngine)

        flutterEngine.dartExecutor.executeDartEntrypoint(
            DartExecutor.DartEntrypoint.createDefault()
        )

        enableEdgeToEdge()
        setContent {
            SampleNativeAndroidTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding),
                        onOpenFlutter = {
                            Log.d("Ankit", "open flutter screen button clicked")
                            startActivity(
                                FlutterActivity
                                    .withCachedEngine("my_engine_id")  // same key you used above
                                    .build(this)
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier, onOpenFlutter: () -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Hello Android!", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                Log.d("MainScreen", "Open Flutter button clicked")
                onOpenFlutter()

            }
        ) {
            Text(text = "Open Flutter Screen")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    SampleNativeAndroidTheme {
        MainScreen(onOpenFlutter = {})
    }
}
