package p311xa;

import Ua.s;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.disney.id.android.Guest;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: WebViewExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroid/webkit/WebView;", "Lza/G;", "b", "(Landroid/webkit/WebView;)V", "a", "", "resource", "e", "(Landroid/webkit/WebView;I)V", "", Guest.DATA, "encoding", "c", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class v1 {
    public static final void a(WebView webView) {
        C4448t.f(webView, "<this>");
        webView.stopLoading();
        webView.loadUrl("about:blank");
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(null);
        ViewParent parent = webView.getParent();
        C4448t.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(webView);
        webView.removeAllViews();
        webView.destroy();
    }

    public static final void b(WebView webView) {
        C4448t.f(webView, "<this>");
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setTextZoom(100);
        settings.setSupportMultipleWindows(true);
        if (s.T("prd", "itg", false, 2, null)) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
    }

    public static final void c(WebView webView, String data, String encoding) {
        C4448t.f(webView, "<this>");
        C4448t.f(data, "data");
        C4448t.f(encoding, "encoding");
        webView.loadDataWithBaseURL(null, data, "text/html", encoding, null);
    }

    public static /* synthetic */ void d(WebView webView, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "utf-8";
        }
        c(webView, str, str2);
    }

    public static final void e(WebView webView, int i10) {
        C4448t.f(webView, "<this>");
        webView.getSettings().setDefaultFontSize(webView.getResources().getDimensionPixelSize(i10));
    }
}
