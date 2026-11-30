package androidx.webkit.internal;

import android.webkit.WebView;
import androidx.webkit.WebViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class ApiHelperForM {
    private ApiHelperForM() {
    }

    public static void postVisualStateCallback(WebView webView, long j, final WebViewCompat.VisualStateCallback visualStateCallback) {
        webView.postVisualStateCallback(j, new WebView.VisualStateCallback() { // from class: androidx.webkit.internal.ApiHelperForM.3
            @Override // android.webkit.WebView.VisualStateCallback
            public void onComplete(long j2) {
                visualStateCallback.onComplete(j2);
            }
        });
    }
}
