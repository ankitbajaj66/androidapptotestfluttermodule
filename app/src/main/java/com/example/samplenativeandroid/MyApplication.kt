import android.app.Application
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineCache
import io.flutter.embedding.engine.dart.DartExecutor

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

//        // Create a FlutterEngine
//        val flutterEngine = FlutterEngine(this)
//
//        // Start executing Dart code
//        flutterEngine.dartExecutor.executeDartEntrypoint(
//            DartExecutor.DartEntrypoint.createDefault()
//        )
//
//        // Cache the engine with a key "my_engine_id"
//        FlutterEngineCache.getInstance().put("my_engine_id", flutterEngine)
    }
}
