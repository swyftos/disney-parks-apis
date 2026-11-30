package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import android.webkit.WebView;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0002\"#B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0016J \u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0016J \u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J \u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\fH\u0016J0\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J(\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010!\u001a\u00020\u000eH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "ucWebViewLifecyclePluginListener", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin$UCWebViewLifecyclePluginListener;", "isUCEnabled", "", "getId", "", "init", "", "onStart", "webView", "Landroid/webkit/WebView;", "url", "onLoading", "progressValue", "", "onFinish", "onReady", "jsonResponse", "onCancel", "cancelType", "onError", "errorType", "errorCode", CheckoutCouchbaseConstants.DESCRIPTION, "onTimeout", "timeoutType", "onDisabled", "UCWebViewLifecyclePluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UCWebViewLifecyclePlugin extends WebViewLifecyclePlugin implements WebViewLifecyclePluginListener {

    @NotNull
    public static final String Id = "UCWebViewLifecyclePlugin";
    private static final int LOADING_COMPLETE = 100;

    @NotNull
    private static final String TAG;
    private boolean isUCEnabled;

    @Nullable
    private UCWebViewLifecyclePluginListener ucWebViewLifecyclePluginListener;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u001a\u0010\u0007\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin$UCWebViewLifecyclePluginListener;", "", "onInterceptUrlStart", "", "onStartLoadingScreen", "url", "", "onLoadingInProgressScreen", "progressValue", "", "onFinishLoadingScreen", "onFinishedCalled", "", "onTimeoutCalled", "onDisabledWebView", "injectCustomHeadersIntoWebView", "webView", "Landroid/webkit/WebView;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface UCWebViewLifecyclePluginListener {
        void injectCustomHeadersIntoWebView(@NotNull WebView webView, @NotNull String url);

        void onDisabledWebView();

        void onFinishLoadingScreen(@Nullable String url, boolean onFinishedCalled);

        void onInterceptUrlStart();

        void onLoadingInProgressScreen(@Nullable String url, int progressValue);

        void onStartLoadingScreen(@Nullable String url);

        void onTimeoutCalled();
    }

    static {
        String simpleName = UCWebViewLifecyclePlugin.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    public UCWebViewLifecyclePlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        setWebViewLifecyclePluginListener(this);
    }

    @NotNull
    public String getId() {
        return "UCWebViewLifecyclePlugin";
    }

    public final void init(@NotNull UCWebViewLifecyclePluginListener ucWebViewLifecyclePluginListener, boolean isUCEnabled) {
        Intrinsics.checkNotNullParameter(ucWebViewLifecyclePluginListener, "ucWebViewLifecyclePluginListener");
        this.ucWebViewLifecyclePluginListener = ucWebViewLifecyclePluginListener;
        this.isUCEnabled = isUCEnabled;
    }

    public void onCancel(@NotNull WebView webView, int cancelType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onCancel() Cancelled because of : " + cancelType + ", URL : " + url);
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener = this.ucWebViewLifecyclePluginListener;
        if (uCWebViewLifecyclePluginListener != null) {
            uCWebViewLifecyclePluginListener.onFinishLoadingScreen(url, false);
        }
    }

    public void onDisabled() {
        RAHybridLog.e(TAG, "onDisabled()");
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener = this.ucWebViewLifecyclePluginListener;
        if (uCWebViewLifecyclePluginListener != null) {
            uCWebViewLifecyclePluginListener.onFinishLoadingScreen(null, false);
        }
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener2 = this.ucWebViewLifecyclePluginListener;
        if (uCWebViewLifecyclePluginListener2 != null) {
            uCWebViewLifecyclePluginListener2.onDisabledWebView();
        }
    }

    public void onError(@NotNull WebView webView, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, CheckoutCouchbaseConstants.DESCRIPTION);
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.e(TAG, "onError() Type: " + errorType + ", Error Code: " + errorCode + ", Description: " + description + ", URL : " + url);
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener = this.ucWebViewLifecyclePluginListener;
        if (uCWebViewLifecyclePluginListener != null) {
            uCWebViewLifecyclePluginListener.onFinishLoadingScreen(url, false);
        }
    }

    public void onFinish(@NotNull WebView webView, @NotNull String url) {
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onFinish() URL : " + url);
        if (StringsKt.contains$default(url, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(url, HybridUtilities.BUNDLE_HOST_NAME, false, 2, (Object) null) || (uCWebViewLifecyclePluginListener = this.ucWebViewLifecyclePluginListener) == null) {
            return;
        }
        uCWebViewLifecyclePluginListener.onFinishLoadingScreen(url, true);
    }

    public void onLoading(@NotNull WebView webView, int progressValue, @NotNull String url) {
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onLoading() progress : " + progressValue + ", URL : " + url);
        if (progressValue != 100) {
            UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener2 = this.ucWebViewLifecyclePluginListener;
            if (uCWebViewLifecyclePluginListener2 != null) {
                uCWebViewLifecyclePluginListener2.onLoadingInProgressScreen(url, progressValue);
                return;
            }
            return;
        }
        if (StringsKt.contains$default(url, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(url, HybridUtilities.BUNDLE_HOST_NAME, false, 2, (Object) null) || (uCWebViewLifecyclePluginListener = this.ucWebViewLifecyclePluginListener) == null) {
            return;
        }
        uCWebViewLifecyclePluginListener.onFinishLoadingScreen(url, false);
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onReady() JSON Response: " + jsonResponse + ", URL : " + url);
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener = this.ucWebViewLifecyclePluginListener;
        if (uCWebViewLifecyclePluginListener != null) {
            uCWebViewLifecyclePluginListener.onFinishLoadingScreen(url, false);
        }
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onStart() URL : " + url);
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener2 = this.ucWebViewLifecyclePluginListener;
        if (uCWebViewLifecyclePluginListener2 != null) {
            uCWebViewLifecyclePluginListener2.onStartLoadingScreen(url);
        }
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener3 = this.ucWebViewLifecyclePluginListener;
        if (uCWebViewLifecyclePluginListener3 != null) {
            uCWebViewLifecyclePluginListener3.injectCustomHeadersIntoWebView(webView, url);
        }
        if (((this.isUCEnabled || !(StringsKt.contains$default(url, UniversalCheckoutConstants.SECURE_CHECKOUT, false, 2, (Object) null) || StringsKt.contains$default(url, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(url, HybridUtilities.BUNDLE_HOST_NAME, false, 2, (Object) null))) && !StringsKt.contains$default(url, UniversalCheckoutConstants.MY_PLANS_LINK, false, 2, (Object) null)) || (uCWebViewLifecyclePluginListener = this.ucWebViewLifecyclePluginListener) == null) {
            return;
        }
        uCWebViewLifecyclePluginListener.onInterceptUrlStart();
    }

    public void onTimeout(@NotNull WebView webView, int timeoutType, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, CheckoutCouchbaseConstants.DESCRIPTION);
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.e(TAG, "onTimeout() time : " + timeoutType + ", Description : " + description + ", URL : " + url);
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener = this.ucWebViewLifecyclePluginListener;
        if (uCWebViewLifecyclePluginListener != null) {
            uCWebViewLifecyclePluginListener.onFinishLoadingScreen(url, false);
        }
        UCWebViewLifecyclePluginListener uCWebViewLifecyclePluginListener2 = this.ucWebViewLifecyclePluginListener;
        if (uCWebViewLifecyclePluginListener2 != null) {
            uCWebViewLifecyclePluginListener2.onTimeoutCalled();
        }
    }
}
