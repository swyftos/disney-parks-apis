package com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins;

import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsWebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "injectCustomHeadersIntoWebView", "", "webView", "Landroid/webkit/WebView;", "url", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ParkReservationsWebViewLifecyclePluginListener extends WebViewLifecyclePluginListener {
    void injectCustomHeadersIntoWebView(@NotNull WebView webView, @NotNull String url);
}
