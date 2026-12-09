package me.loertscher.hillandwing;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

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
}
