package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins;

import android.webkit.WebView;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0002\u001c\u001dB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0016J \u0010\u0011\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\nH\u0016J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0016J \u0010\u0015\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J \u0010\u0017\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\nH\u0016J0\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J(\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u001b\u001a\u00020\fH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridWebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridWebViewLifecyclePlugin$TicketSalesHybridWebViewLifecyclePluginListener;", "getId", "", "setListener", "", "onStart", "webView", "Landroid/webkit/WebView;", "s", "onLoading", "i", "", "onFinish", "onReady", "s1", "onCancel", "onError", "i1", "onTimeout", "onDisabled", "TicketSalesHybridWebViewLifecyclePluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesHybridWebViewLifecyclePlugin extends WebViewLifecyclePlugin implements WebViewLifecyclePluginListener {

    @NotNull
    public static final String Id = "TicketSalesHybridWebViewLifecyclePlugin";

    @Nullable
    private TicketSalesHybridWebViewLifecyclePluginListener listener;
    private static final String TAG = TicketSalesHybridWebViewLifecyclePlugin.class.getSimpleName();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridWebViewLifecyclePlugin$TicketSalesHybridWebViewLifecyclePluginListener;", "", "onStartLoadingScreen", "", "onFinishLoadingScreen", "onDisabledWebView", "injectCustomHeadersIntoWebView", "webView", "Landroid/webkit/WebView;", "url", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TicketSalesHybridWebViewLifecyclePluginListener {
        void injectCustomHeadersIntoWebView(@NotNull WebView webView, @NotNull String url);

        void onDisabledWebView();

        void onFinishLoadingScreen();

        void onStartLoadingScreen();
    }

    public TicketSalesHybridWebViewLifecyclePlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        setWebViewLifecyclePluginListener(this);
    }

    @NotNull
    public String getId() {
        return "TicketSalesHybridWebViewLifecyclePlugin";
    }

    public void onCancel(@NotNull WebView webView, int i, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        TicketSalesHybridWebViewLifecyclePluginListener ticketSalesHybridWebViewLifecyclePluginListener = this.listener;
        Intrinsics.checkNotNull(ticketSalesHybridWebViewLifecyclePluginListener);
        ticketSalesHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        RAHybridLog.d(TAG, "onCancel() Cancelled because of : " + i + ", URL : " + s);
    }

    public void onDisabled() {
        TicketSalesHybridWebViewLifecyclePluginListener ticketSalesHybridWebViewLifecyclePluginListener = this.listener;
        Intrinsics.checkNotNull(ticketSalesHybridWebViewLifecyclePluginListener);
        ticketSalesHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        TicketSalesHybridWebViewLifecyclePluginListener ticketSalesHybridWebViewLifecyclePluginListener2 = this.listener;
        Intrinsics.checkNotNull(ticketSalesHybridWebViewLifecyclePluginListener2);
        ticketSalesHybridWebViewLifecyclePluginListener2.onDisabledWebView();
        RAHybridLog.d(TAG, "onDisabled()");
    }

    public void onError(@NotNull WebView webView, int i, int i1, @NotNull String s, @NotNull String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        TicketSalesHybridWebViewLifecyclePluginListener ticketSalesHybridWebViewLifecyclePluginListener = this.listener;
        Intrinsics.checkNotNull(ticketSalesHybridWebViewLifecyclePluginListener);
        ticketSalesHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        RAHybridLog.e(TAG, "onError() Type: " + i + ", Error Code: " + i1 + ", Description: " + s + ", URL : " + s1);
    }

    public void onFinish(@NotNull WebView webView, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        if (!StringsKt.contains$default(s, UniversalCheckoutConstants.ADMISSION_TICKETS, false, 2, (Object) null) && !StringsKt.contains$default(s, "checkout-booking", false, 2, (Object) null)) {
            TicketSalesHybridWebViewLifecyclePluginListener ticketSalesHybridWebViewLifecyclePluginListener = this.listener;
            Intrinsics.checkNotNull(ticketSalesHybridWebViewLifecyclePluginListener);
            ticketSalesHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        }
        RAHybridLog.d(TAG, "onFinish URL : " + s);
    }

    public void onLoading(@NotNull WebView webView, int i, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        RAHybridLog.d(TAG, "onLoading() progress : " + i + ", URL : " + s);
    }

    public void onReady(@NotNull WebView webView, @NotNull String s, @NotNull String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        TicketSalesHybridWebViewLifecyclePluginListener ticketSalesHybridWebViewLifecyclePluginListener = this.listener;
        Intrinsics.checkNotNull(ticketSalesHybridWebViewLifecyclePluginListener);
        ticketSalesHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        RAHybridLog.d(TAG, "onReady() JSON Response: " + s + ", URL : " + s1);
    }

    public void onStart(@NotNull WebView webView, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        TicketSalesHybridWebViewLifecyclePluginListener ticketSalesHybridWebViewLifecyclePluginListener = this.listener;
        Intrinsics.checkNotNull(ticketSalesHybridWebViewLifecyclePluginListener);
        ticketSalesHybridWebViewLifecyclePluginListener.onStartLoadingScreen();
        TicketSalesHybridWebViewLifecyclePluginListener ticketSalesHybridWebViewLifecyclePluginListener2 = this.listener;
        Intrinsics.checkNotNull(ticketSalesHybridWebViewLifecyclePluginListener2);
        ticketSalesHybridWebViewLifecyclePluginListener2.injectCustomHeadersIntoWebView(webView, s);
        RAHybridLog.d(TAG, "onStart() URL : $url");
    }

    public void onTimeout(@NotNull WebView webView, int i, @NotNull String s, @NotNull String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        TicketSalesHybridWebViewLifecyclePluginListener ticketSalesHybridWebViewLifecyclePluginListener = this.listener;
        Intrinsics.checkNotNull(ticketSalesHybridWebViewLifecyclePluginListener);
        ticketSalesHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        RAHybridLog.e(TAG, "onTimeout() time : " + i + ", Description : " + s + ", URL : " + s1);
    }

    public final void setListener(@Nullable TicketSalesHybridWebViewLifecyclePluginListener listener) {
        this.listener = listener;
    }
}
