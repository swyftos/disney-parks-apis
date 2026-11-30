package com.disney.wdpro.commerce_hybrid_ui.dine.plugins;

import android.webkit.WebView;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.dine.config.DineHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.dine.utils.ForbiddenCountriesHelper;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0002\u001f B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0014\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J \u0010\u0016\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J0\u0010\u0017\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J(\u0010\u001c\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J\b\u0010\u001d\u001a\u00020\nH\u0016J\b\u0010\u001e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridWebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridWebViewLifecyclePlugin$DineHybridWebViewLifecyclePluginListener;", "setListener", "", "onStart", "webView", "Landroid/webkit/WebView;", "s", "", "onLoading", "i", "", "onFinish", "onReady", "s1", "onCancel", "onError", "type", "errorCode", "errorMessage", "url", "onTimeout", "onDisabled", "getId", "DineHybridWebViewLifecyclePluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineHybridWebViewLifecyclePlugin extends WebViewLifecyclePlugin implements WebViewLifecyclePluginListener {

    @NotNull
    public static final String Id = "DineHybridWebViewLifecyclePlugin";
    private DineHybridWebViewLifecyclePluginListener listener;
    private static final String TAG = DineHybridWebViewLifecyclePlugin.class.getSimpleName();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridWebViewLifecyclePlugin$DineHybridWebViewLifecyclePluginListener;", "", "onStartLoadingScreen", "", "onFinishLoadingScreen", "onDisabledWebView", "onTimeoutCalled", "onErrorCalled", "onUkOrEuSiteDetected", "url", "", "onReady", "injectCustomHeadersIntoWebView", "webView", "Landroid/webkit/WebView;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DineHybridWebViewLifecyclePluginListener {
        void injectCustomHeadersIntoWebView(@NotNull WebView webView, @NotNull String url);

        void onDisabledWebView();

        void onErrorCalled();

        void onFinishLoadingScreen();

        void onReady();

        void onStartLoadingScreen();

        void onTimeoutCalled();

        void onUkOrEuSiteDetected(@NotNull String url);
    }

    public DineHybridWebViewLifecyclePlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        setWebViewLifecyclePluginListener(this);
    }

    @NotNull
    public String getId() {
        return "DineHybridWebViewLifecyclePlugin";
    }

    public void onCancel(@NotNull WebView webView, int i, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener = this.listener;
        if (dineHybridWebViewLifecyclePluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridWebViewLifecyclePluginListener = null;
        }
        dineHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        RAHybridLog.d(TAG, "onCancel() Cancelled because of : " + i + ", URL : " + s);
    }

    public void onDisabled() {
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener = this.listener;
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener2 = null;
        if (dineHybridWebViewLifecyclePluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridWebViewLifecyclePluginListener = null;
        }
        dineHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener3 = this.listener;
        if (dineHybridWebViewLifecyclePluginListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        } else {
            dineHybridWebViewLifecyclePluginListener2 = dineHybridWebViewLifecyclePluginListener3;
        }
        dineHybridWebViewLifecyclePluginListener2.onDisabledWebView();
        RAHybridLog.d(TAG, "onDisabled()");
    }

    public void onError(@NotNull WebView webView, int type, int errorCode, @NotNull String errorMessage, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(url, "url");
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener = this.listener;
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener2 = null;
        if (dineHybridWebViewLifecyclePluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridWebViewLifecyclePluginListener = null;
        }
        dineHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        if (errorCode >= 400 && StringsKt.contains$default(url, "/dine-res/", false, 2, (Object) null)) {
            DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener3 = this.listener;
            if (dineHybridWebViewLifecyclePluginListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                dineHybridWebViewLifecyclePluginListener2 = dineHybridWebViewLifecyclePluginListener3;
            }
            dineHybridWebViewLifecyclePluginListener2.onErrorCalled();
        }
        RAHybridLog.e(TAG, "onError() Type: " + type + ", Error Code: " + errorCode + ", Description: " + errorMessage + ", URL : " + url);
    }

    public void onFinish(@NotNull WebView webView, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener = null;
        if (!StringsKt.contains$default(s, DineHybridConstants.DINE_RES_URL, false, 2, (Object) null) && !StringsKt.contains$default(s, "checkout-booking", false, 2, (Object) null)) {
            DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener2 = this.listener;
            if (dineHybridWebViewLifecyclePluginListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                dineHybridWebViewLifecyclePluginListener = dineHybridWebViewLifecyclePluginListener2;
            }
            dineHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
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
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener = this.listener;
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener2 = null;
        if (dineHybridWebViewLifecyclePluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridWebViewLifecyclePluginListener = null;
        }
        dineHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener3 = this.listener;
        if (dineHybridWebViewLifecyclePluginListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        } else {
            dineHybridWebViewLifecyclePluginListener2 = dineHybridWebViewLifecyclePluginListener3;
        }
        dineHybridWebViewLifecyclePluginListener2.onReady();
        RAHybridLog.d(TAG, "onReady() JSON Response: " + s + ", URL : " + s1);
    }

    public void onStart(@NotNull WebView webView, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener = this.listener;
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener2 = null;
        if (dineHybridWebViewLifecyclePluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridWebViewLifecyclePluginListener = null;
        }
        dineHybridWebViewLifecyclePluginListener.onStartLoadingScreen();
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener3 = this.listener;
        if (dineHybridWebViewLifecyclePluginListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridWebViewLifecyclePluginListener3 = null;
        }
        dineHybridWebViewLifecyclePluginListener3.injectCustomHeadersIntoWebView(webView, s);
        if (StringsKt.contains$default(s, ForbiddenCountriesHelper.DISNEYWORLD_UK_URL, false, 2, (Object) null) || StringsKt.contains$default(s, ForbiddenCountriesHelper.DISNEYWORLD_EU_URL, false, 2, (Object) null)) {
            webView.stopLoading();
            DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener4 = this.listener;
            if (dineHybridWebViewLifecyclePluginListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                dineHybridWebViewLifecyclePluginListener2 = dineHybridWebViewLifecyclePluginListener4;
            }
            dineHybridWebViewLifecyclePluginListener2.onUkOrEuSiteDetected(s);
        }
        RAHybridLog.d(TAG, "onStart() URL : $url");
    }

    public void onTimeout(@NotNull WebView webView, int i, @NotNull String s, @NotNull String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener = this.listener;
        DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener2 = null;
        if (dineHybridWebViewLifecyclePluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridWebViewLifecyclePluginListener = null;
        }
        dineHybridWebViewLifecyclePluginListener.onFinishLoadingScreen();
        if (!StringsKt.contains$default(s, CommerceHybridConstants.QUEUE_IT_WAITING_ROOM_URL, false, 2, (Object) null)) {
            DineHybridWebViewLifecyclePluginListener dineHybridWebViewLifecyclePluginListener3 = this.listener;
            if (dineHybridWebViewLifecyclePluginListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                dineHybridWebViewLifecyclePluginListener2 = dineHybridWebViewLifecyclePluginListener3;
            }
            dineHybridWebViewLifecyclePluginListener2.onTimeoutCalled();
        }
        RAHybridLog.e(TAG, "onTimeout() time : " + i + ", Description : " + s + ", URL : " + s1);
    }

    public final void setListener(@NotNull DineHybridWebViewLifecyclePluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
