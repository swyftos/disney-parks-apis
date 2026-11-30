package com.newrelic.agent.android.instrumentation;

import android.webkit.WebView;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class WebViewInstrumentation {
    @ReplaceCallSite(isStatic = true, scope = "android.webkit.WebView")
    public static void loadUrl(WebView webView, String str) {
        webView.loadUrl(str);
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBVIEW_LOAD_URL);
    }

    @ReplaceCallSite(isStatic = true, scope = "android.webkit.WebView")
    public static void loadUrl(WebView webView, String str, Map<String, String> map) {
        webView.loadUrl(str, map);
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBVIEW_LOAD_URL);
    }

    @ReplaceCallSite(isStatic = true, scope = "android.webkit.WebView")
    public static void postUrl(WebView webView, String str, byte[] bArr) {
        webView.postUrl(str, bArr);
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBVIEW_POST_URL);
    }
}
