package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins;

import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0002$%B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ'\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J7\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001c\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridWebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "getId", "()Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "s", "", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "i", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "s1", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "onCancel", "i1", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "()V", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridWebViewLifecyclePlugin$b;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridWebViewLifecyclePlugin$b;", "Companion", "b", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesHybridWebViewLifecyclePlugin extends WebViewLifecyclePlugin implements WebViewLifecyclePluginListener {
    private static final String TAG = TicketSalesHybridWebViewLifecyclePlugin.class.getSimpleName();
    private b listener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridWebViewLifecyclePlugin$b;", "", "", "k", "()V", "j", "m", "Landroid/webkit/WebView;", "webView", "", "url", "l", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void j();

        void k();

        void l(WebView webView, String url);

        void m();
    }

    public TicketSalesHybridWebViewLifecyclePlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        setWebViewLifecyclePluginListener(this);
    }

    public String getId() {
        return "TicketSalesHybridWebViewLifecyclePlugin";
    }

    public void onCancel(WebView webView, int i, String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        b bVar = this.listener;
        Intrinsics.checkNotNull(bVar);
        bVar.j();
        RAHybridLog.d(TAG, "onCancel() Cancelled because of : " + i + ", URL : " + s);
    }

    public void onDisabled() {
        b bVar = this.listener;
        Intrinsics.checkNotNull(bVar);
        bVar.j();
        b bVar2 = this.listener;
        Intrinsics.checkNotNull(bVar2);
        bVar2.m();
        RAHybridLog.d(TAG, "onDisabled()");
    }

    public void onError(WebView webView, int i, int i1, String s, String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        b bVar = this.listener;
        Intrinsics.checkNotNull(bVar);
        bVar.j();
        RAHybridLog.e(TAG, "onError() Type: " + i + ", Error Code: " + i1 + ", Description: " + s + ", URL : " + s1);
    }

    public void onFinish(WebView webView, String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        if (!StringsKt.contains$default(s, "admission/tickets", false, 2, (Object) null) && !StringsKt.contains$default(s, "checkout-booking", false, 2, (Object) null)) {
            b bVar = this.listener;
            Intrinsics.checkNotNull(bVar);
            bVar.j();
        }
        RAHybridLog.d(TAG, "onFinish URL : " + s);
    }

    public void onLoading(WebView webView, int i, String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        RAHybridLog.d(TAG, "onLoading() progress : " + i + ", URL : " + s);
    }

    public void onReady(WebView webView, String s, String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        b bVar = this.listener;
        Intrinsics.checkNotNull(bVar);
        bVar.j();
        RAHybridLog.d(TAG, "onReady() JSON Response: " + s + ", URL : " + s1);
    }

    public void onStart(WebView webView, String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        b bVar = this.listener;
        Intrinsics.checkNotNull(bVar);
        bVar.k();
        b bVar2 = this.listener;
        Intrinsics.checkNotNull(bVar2);
        bVar2.l(webView, s);
        RAHybridLog.d(TAG, "onStart() URL : $url");
    }

    public void onTimeout(WebView webView, int i, String s, String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        b bVar = this.listener;
        Intrinsics.checkNotNull(bVar);
        bVar.j();
        RAHybridLog.e(TAG, "onTimeout() time : " + i + ", Description : " + s + ", URL : " + s1);
    }
}
