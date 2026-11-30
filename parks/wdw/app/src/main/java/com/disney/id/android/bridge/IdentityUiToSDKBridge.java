package com.disney.id.android.bridge;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\rH\u0007J\b\u0010\u0012\u001a\u00020\u000bH\u0007J\b\u0010\u0013\u001a\u00020\u000bH\u0007J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\rH\u0007J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0007J\b\u0010\u001b\u001a\u00020\u000bH\u0007J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\rH\u0007J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\rH\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/id/android/bridge/IdentityUiToSDKBridge;", C4Constants.LogDomain.DEFAULT, "webView", "Landroid/webkit/WebView;", "listener", "Lcom/disney/id/android/bridge/JavascriptBridgeListener;", "<init>", "(Landroid/webkit/WebView;Lcom/disney/id/android/bridge/JavascriptBridgeListener;)V", "baseBridge", "Lcom/disney/id/android/bridge/IdentityBridge;", "getConfig", C4Constants.LogDomain.DEFAULT, "json", C4Constants.LogDomain.DEFAULT, "getData", "setData", "clearData", "jsonBody", "pageReady", "close", "flowResult", "showLoader", "visible", C4Constants.LogDomain.DEFAULT, "setCloseBehavior", "shouldShowClose", "shouldPreventBackButtonAction", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "openUrl", "url", "biometricsCheck", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentityUiToSDKBridge {

    @NotNull
    public static final String TAG = "IdentityUiToSDKBridge";

    @NotNull
    private final IdentityBridge baseBridge;
    public static final int $stable = 8;

    public IdentityUiToSDKBridge(@NotNull WebView webView, @NotNull JavascriptBridgeListener javascriptBridgeListener) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(javascriptBridgeListener, "listener");
        this.baseBridge = new IdentityBridge(webView, javascriptBridgeListener);
    }

    @JavascriptInterface
    public final void biometricsCheck(@NotNull String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.biometricsCheck(jsonBody);
    }

    @JavascriptInterface
    public final void clearData(@NotNull String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.clearData(jsonBody);
    }

    @JavascriptInterface
    public final void close() {
        this.baseBridge.close();
    }

    @JavascriptInterface
    public final void flowResult(@NotNull String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.flowResult(jsonBody);
    }

    @JavascriptInterface
    public final void getConfig(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.baseBridge.getConfig(json);
    }

    @JavascriptInterface
    public final void getData(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.baseBridge.getData(json);
    }

    @JavascriptInterface
    public final void logout() {
        this.baseBridge.logout();
    }

    @JavascriptInterface
    public final void openUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.baseBridge.openUrl(url);
    }

    @JavascriptInterface
    public final void pageReady() {
        this.baseBridge.pageReady();
    }

    @JavascriptInterface
    public final void setCloseBehavior(boolean shouldShowClose, boolean shouldPreventBackButtonAction) {
        this.baseBridge.setCloseBehavior(shouldShowClose, shouldPreventBackButtonAction);
    }

    @JavascriptInterface
    public final void setData(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.baseBridge.setData(json);
    }

    @JavascriptInterface
    public final void showLoader(boolean visible) {
        this.baseBridge.showLoader(visible);
    }
}
