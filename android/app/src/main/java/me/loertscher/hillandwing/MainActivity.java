package me.loertscher.hillandwing;

import android.os.Build;
import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.WebSettings;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        // draw into the camera cut-out too, and hide status and navigation bar (full screen)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = Build.VERSION.SDK_INT >= Build.VERSION_CODES.R
                ? WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS
                : WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
        }
        hideBars();
        // always fetch the newest game (the test app loads it live from the web)
        if (bridge != null && bridge.getWebView() != null) {
            bridge.getWebView().getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
            if (bridge.getConfig().getServerUrl() != null) {   // test app: drop what the first load may have taken from the cache
                bridge.getWebView().clearCache(true);
                bridge.getWebView().reload();
            }
        }

        // Android back key: the game closes a dialog or opens its menu.
        // Only on the home screen does it answer "exit", and then the app closes.
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (bridge == null || bridge.getWebView() == null) {
                    finish();
                    return;
                }
                bridge.getWebView().evaluateJavascript(
                    "window.hwBack ? window.hwBack() : 'exit'",
                    result -> {
                        if (result == null || result.contains("exit")) {
                            finish();
                        }
                    });
            }
        });
    }

    // full screen: the bars come back for a moment with a swipe from the edge, then hide again
    private void hideBars() {
        WindowInsetsControllerCompat c = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        c.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
        c.hide(WindowInsetsCompat.Type.systemBars());
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) hideBars();
    }
}
