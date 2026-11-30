package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import android.webkit.WebView;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0002-\u000fB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J'\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J7\u0010#\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010$J/\u0010&\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010)R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010+¨\u0006."}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "getId", "()Ljava/lang/String;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin$b;", "ucWebViewLifecyclePluginListener", "", "isUCEnabled", "", "a", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin$b;Z)V", "Landroid/webkit/WebView;", "webView", "url", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", "errorCode", ResortConfigurationModel.MB_DESC_KEY, "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "()V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin$b;", "Z", "Companion", "b", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UCWebViewLifecyclePlugin extends WebViewLifecyclePlugin implements WebViewLifecyclePluginListener {
    private static final String TAG;
    private boolean isUCEnabled;
    private b ucWebViewLifecyclePluginListener;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin$b;", "", "", "e", "()V", "", "url", "g", "(Ljava/lang/String;)V", "", "progressValue", "h", "(Ljava/lang/String;I)V", "", "onFinishedCalled", "f", "(Ljava/lang/String;Z)V", "C", "m", "Landroid/webkit/WebView;", "webView", "l", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void C();

        void e();

        void f(String url, boolean onFinishedCalled);

        void g(String url);

        void h(String url, int progressValue);

        void l(WebView webView, String url);

        void m();
    }

    static {
        String simpleName = UCWebViewLifecyclePlugin.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    public UCWebViewLifecyclePlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        setWebViewLifecyclePluginListener(this);
    }

    public final void a(b ucWebViewLifecyclePluginListener, boolean isUCEnabled) {
        Intrinsics.checkNotNullParameter(ucWebViewLifecyclePluginListener, "ucWebViewLifecyclePluginListener");
        this.ucWebViewLifecyclePluginListener = ucWebViewLifecyclePluginListener;
        this.isUCEnabled = isUCEnabled;
    }

    public String getId() {
        return "UCWebViewLifecyclePlugin";
    }

    public void onCancel(WebView webView, int cancelType, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onCancel() Cancelled because of : " + cancelType + ", URL : " + url);
        b bVar = this.ucWebViewLifecyclePluginListener;
        if (bVar != null) {
            bVar.f(url, false);
        }
    }

    public void onDisabled() {
        RAHybridLog.e(TAG, "onDisabled()");
        b bVar = this.ucWebViewLifecyclePluginListener;
        if (bVar != null) {
            bVar.f(null, false);
        }
        b bVar2 = this.ucWebViewLifecyclePluginListener;
        if (bVar2 != null) {
            bVar2.m();
        }
    }

    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.e(TAG, "onError() Type: " + errorType + ", Error Code: " + errorCode + ", Description: " + description + ", URL : " + url);
        b bVar = this.ucWebViewLifecyclePluginListener;
        if (bVar != null) {
            bVar.f(url, false);
        }
    }

    public void onFinish(WebView webView, String url) {
        b bVar;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onFinish() URL : " + url);
        if (StringsKt.contains$default(url, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(url, "embedded.disney.go.com", false, 2, (Object) null) || (bVar = this.ucWebViewLifecyclePluginListener) == null) {
            return;
        }
        bVar.f(url, true);
    }

    public void onLoading(WebView webView, int progressValue, String url) {
        b bVar;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onLoading() progress : " + progressValue + ", URL : " + url);
        if (progressValue != 100) {
            b bVar2 = this.ucWebViewLifecyclePluginListener;
            if (bVar2 != null) {
                bVar2.h(url, progressValue);
                return;
            }
            return;
        }
        if (StringsKt.contains$default(url, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(url, "embedded.disney.go.com", false, 2, (Object) null) || (bVar = this.ucWebViewLifecyclePluginListener) == null) {
            return;
        }
        bVar.f(url, false);
    }

    public void onReady(WebView webView, String jsonResponse, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onReady() JSON Response: " + jsonResponse + ", URL : " + url);
        b bVar = this.ucWebViewLifecyclePluginListener;
        if (bVar != null) {
            bVar.f(url, false);
        }
    }

    public void onStart(WebView webView, String url) {
        b bVar;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onStart() URL : " + url);
        b bVar2 = this.ucWebViewLifecyclePluginListener;
        if (bVar2 != null) {
            bVar2.g(url);
        }
        b bVar3 = this.ucWebViewLifecyclePluginListener;
        if (bVar3 != null) {
            bVar3.l(webView, url);
        }
        if (((this.isUCEnabled || !(StringsKt.contains$default(url, "secure-checkout", false, 2, (Object) null) || StringsKt.contains$default(url, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(url, "embedded.disney.go.com", false, 2, (Object) null))) && !StringsKt.contains$default(url, "/plan", false, 2, (Object) null)) || (bVar = this.ucWebViewLifecyclePluginListener) == null) {
            return;
        }
        bVar.e();
    }

    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.e(TAG, "onTimeout() time : " + timeoutType + ", Description : " + description + ", URL : " + url);
        b bVar = this.ucWebViewLifecyclePluginListener;
        if (bVar != null) {
            bVar.f(url, false);
        }
        b bVar2 = this.ucWebViewLifecyclePluginListener;
        if (bVar2 != null) {
            bVar2.C();
        }
    }
}
