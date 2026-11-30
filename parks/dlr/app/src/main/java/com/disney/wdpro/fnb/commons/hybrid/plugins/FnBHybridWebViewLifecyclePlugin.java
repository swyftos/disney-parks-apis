package com.disney.wdpro.fnb.commons.hybrid.plugins;

import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import fp.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0017\b\u0007\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0002*\nB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0013J'\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u0017J7\u0010!\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"J/\u0010$\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010(¨\u0006+"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/plugins/FnBHybridWebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "Lcom/disney/wdpro/fnb/commons/hybrid/plugins/FnBHybridWebViewLifecyclePlugin$b;", "listener", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/fnb/commons/hybrid/plugins/FnBHybridWebViewLifecyclePlugin$b;)V", StringUtils.EMPTY, "getId", "()Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "url", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", StringUtils.EMPTY, "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", "errorCode", a.ERROR_DESCRIPTION_KEY, "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "()V", "Lcom/disney/wdpro/fnb/commons/hybrid/plugins/FnBHybridWebViewLifecyclePlugin$b;", "Companion", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnBHybridWebViewLifecyclePlugin extends WebViewLifecyclePlugin implements WebViewLifecyclePluginListener {

    @NotNull
    public static final String ID = "FnBHybridWebViewLifecyclePlugin";
    private b listener;
    public static final int $stable = 8;
    private static final String TAG = FnBHybridWebViewLifecyclePlugin.class.getSimpleName();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J'\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/plugins/FnBHybridWebViewLifecyclePlugin$b;", StringUtils.EMPTY, StringUtils.EMPTY, "onStartLoadingScreen", "()V", "onFinishLoadingScreen", "onDisabledWebView", "onTimeoutCalled", StringUtils.EMPTY, "errorType", "errorCode", StringUtils.EMPTY, a.ERROR_DESCRIPTION_KEY, "onErrorCalled", "(IILjava/lang/String;)V", "onReady", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void onDisabledWebView();

        void onErrorCalled(int errorType, int errorCode, @NotNull String description);

        void onFinishLoadingScreen();

        void onReady();

        void onStartLoadingScreen();

        void onTimeoutCalled();
    }

    public FnBHybridWebViewLifecyclePlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        setWebViewLifecyclePluginListener(this);
    }

    public final void a(@NotNull b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @NotNull
    public String getId() {
        return ID;
    }

    public void onCancel(@NotNull WebView webView, int cancelType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        b bVar = this.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.onFinishLoadingScreen();
        RAHybridLog.d(TAG, "onCancel() Cancelled because of: " + cancelType + ", URL: " + url);
    }

    public void onDisabled() {
        b bVar = this.listener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.onFinishLoadingScreen();
        b bVar3 = this.listener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        } else {
            bVar2 = bVar3;
        }
        bVar2.onDisabledWebView();
        RAHybridLog.d(TAG, "onDisabled() WebView is disabled");
    }

    public void onError(@NotNull WebView webView, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, a.ERROR_DESCRIPTION_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.e(TAG, "onError() Error Type: " + errorType + ", Error Code: " + errorCode + ", Description: " + description + ", URL: " + url);
        b bVar = this.listener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.onFinishLoadingScreen();
        b bVar3 = this.listener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        } else {
            bVar2 = bVar3;
        }
        bVar2.onErrorCalled(errorType, errorCode, description);
    }

    public void onFinish(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        b bVar = this.listener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.onFinishLoadingScreen();
        b bVar3 = this.listener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        } else {
            bVar2 = bVar3;
        }
        bVar2.onReady();
        RAHybridLog.d(TAG, "onFinish URL: " + url);
    }

    public void onLoading(@NotNull WebView webView, int progressValue, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onLoading() progress: " + progressValue + ", URL: " + url);
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "onReady() JSON Response: " + jsonResponse + ", URL: " + url);
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        b bVar = this.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.onStartLoadingScreen();
        RAHybridLog.d(TAG, "onStart() URL: " + url);
    }

    public void onTimeout(@NotNull WebView webView, int timeoutType, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, a.ERROR_DESCRIPTION_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        b bVar = this.listener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.onFinishLoadingScreen();
        b bVar3 = this.listener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        } else {
            bVar2 = bVar3;
        }
        bVar2.onTimeoutCalled();
        RAHybridLog.e(TAG, "onTimeout() Timeout Type: " + timeoutType + ", Description: " + description + ", URL: " + url);
    }
}
