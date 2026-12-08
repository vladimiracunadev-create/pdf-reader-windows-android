package cl.vladimiracunadev.pdfreader;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import com.getcapacitor.BridgeActivity;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/** Registra el puente PDF y notifica al WebView cuando llega un intent a la instancia activa. */
public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(PdfIntentPlugin.class);
        super.onCreate(savedInstanceState);
        applySafeAreaToWebView();
    }

    /**
     * Android 16 fuerza edge-to-edge. El WebView queda dentro de las barras del
     * sistema (y sobre el teclado) y los insets se consumen aquí, para que CSS
     * no vuelva a sumarlos con env(safe-area-inset-*).
     */
    private void applySafeAreaToWebView() {
        final View webView = bridge.getWebView();
        final View container = (View) webView.getParent();
        final int handled = WindowInsetsCompat.Type.systemBars()
            | WindowInsetsCompat.Type.displayCutout()
            | WindowInsetsCompat.Type.ime();
        ViewCompat.setOnApplyWindowInsetsListener(container, (view, windowInsets) -> {
            final Insets safe = windowInsets.getInsets(handled);
            final ViewGroup.MarginLayoutParams layout = (ViewGroup.MarginLayoutParams) webView.getLayoutParams();
            layout.setMargins(safe.left, safe.top, safe.right, safe.bottom);
            webView.setLayoutParams(layout);
            return new WindowInsetsCompat.Builder(windowInsets).setInsets(handled, Insets.NONE).build();
        });
        ViewCompat.requestApplyInsets(container);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (!intent.getBooleanExtra(PdfIntentPlugin.SETUP_EXTRA, false) && bridge != null) {
            bridge.getWebView().post(() -> bridge.getWebView().evaluateJavascript("window.dispatchEvent(new Event('pdf-intent'))", null));
        }
    }
}
