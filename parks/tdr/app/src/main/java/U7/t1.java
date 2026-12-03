package U7;

import Ua.s;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: WebViewExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroid/webkit/WebView;", "Lza/G;", "b", "(Landroid/webkit/WebView;)V", "a", "", "resource", "e", "(Landroid/webkit/WebView;I)V", "", "data", "encoding", "c", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class t1 {
    public static final void a(WebView webView) {
        C1346t.f(webView, "<this>");
        webView.stopLoading();
        webView.loadUrl("about:blank");
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(null);
        ViewParent parent = webView.getParent();
        C1346t.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(webView);
        webView.removeAllViews();
        webView.destroy();
    }

    public static final void b(WebView webView) {
        C1346t.f(webView, "<this>");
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
        C1346t.f(webView, "<this>");
        C1346t.f(data, "data");
        C1346t.f(encoding, "encoding");
        webView.loadDataWithBaseURL(null, data, "text/html", encoding, null);
    }

    public static /* synthetic */ void d(WebView webView, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "utf-8";
        }
        c(webView, str, str2);
    }

    public static final void e(WebView webView, int i) {
        C1346t.f(webView, "<this>");
        webView.getSettings().setDefaultFontSize(webView.getResources().getDimensionPixelSize(i));
    }
}
