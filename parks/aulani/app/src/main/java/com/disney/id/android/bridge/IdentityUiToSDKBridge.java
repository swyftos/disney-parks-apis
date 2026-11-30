package com.disney.id.android.bridge;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityUiToSDKBridge.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\rH\u0007J\b\u0010\u0012\u001a\u00020\u000bH\u0007J\b\u0010\u0013\u001a\u00020\u000bH\u0007J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\rH\u0007J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0007J\b\u0010\u001b\u001a\u00020\u000bH\u0007J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\rH\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/bridge/IdentityUiToSDKBridge;", "", "webView", "Landroid/webkit/WebView;", "listener", "Lcom/disney/id/android/bridge/JavascriptBridgeListener;", "<init>", "(Landroid/webkit/WebView;Lcom/disney/id/android/bridge/JavascriptBridgeListener;)V", "baseBridge", "Lcom/disney/id/android/bridge/IdentityBridge;", "getConfig", "", "json", "", "getData", "setData", "clearData", "jsonBody", "pageReady", "close", "flowResult", "showLoader", "visible", "", "setCloseBehavior", "shouldShowClose", "shouldPreventBackButtonAction", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "openUrl", "url", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityUiToSDKBridge {
    private final IdentityBridge baseBridge;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = "IdentityUiToSDKBridge";

    public IdentityUiToSDKBridge(WebView webView, JavascriptBridgeListener javascriptBridgeListener) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(javascriptBridgeListener, "listener");
        this.baseBridge = new IdentityBridge(webView, javascriptBridgeListener);
    }

    /* JADX INFO: compiled from: IdentityUiToSDKBridge.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/bridge/IdentityUiToSDKBridge$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG$IdentitySDK_release", "()Ljava/lang/String;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getTAG$IdentitySDK_release() {
            return IdentityUiToSDKBridge.TAG;
        }
    }

    @JavascriptInterface
    public final void getConfig(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.baseBridge.getConfig(json);
    }

    @JavascriptInterface
    public final void getData(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.baseBridge.getData(json);
    }

    @JavascriptInterface
    public final void setData(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.baseBridge.setData(json);
    }

    @JavascriptInterface
    public final void clearData(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.clearData(jsonBody);
    }

    @JavascriptInterface
    public final void pageReady() {
        this.baseBridge.pageReady();
    }

    @JavascriptInterface
    public final void close() {
        this.baseBridge.close();
    }

    @JavascriptInterface
    public final void flowResult(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.flowResult(jsonBody);
    }

    @JavascriptInterface
    public final void showLoader(boolean visible) {
        this.baseBridge.showLoader(visible);
    }

    @JavascriptInterface
    public final void setCloseBehavior(boolean shouldShowClose, boolean shouldPreventBackButtonAction) {
        this.baseBridge.setCloseBehavior(shouldShowClose, shouldPreventBackButtonAction);
    }

    @JavascriptInterface
    public final void logout() {
        this.baseBridge.logout();
    }

    @JavascriptInterface
    public final void openUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.baseBridge.openUrl(url);
    }
}
