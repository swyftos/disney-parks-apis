package com.urbanairship.webkit;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.urbanairship.javascript.JavaScriptExecutor;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class WebViewJavaScriptExecutor implements JavaScriptExecutor {
    private final WeakReference weakReference;

    public WebViewJavaScriptExecutor(@NonNull WebView webView) {
        this.weakReference = new WeakReference(webView);
    }

    @Override // com.urbanairship.javascript.JavaScriptExecutor
    public void executeJavaScript(@NonNull String str) {
        WebView webView = (WebView) this.weakReference.get();
        if (webView != null) {
            webView.evaluateJavascript(str, null);
        }
    }
}
