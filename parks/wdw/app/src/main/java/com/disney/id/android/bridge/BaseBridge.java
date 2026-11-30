package com.disney.id.android.bridge;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\bH&J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u0011\u001a\u00020\bH&J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\bH&J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\nH&J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/bridge/BaseBridge;", C4Constants.LogDomain.DEFAULT, "isPageReady", C4Constants.LogDomain.DEFAULT, "()Z", "setPageReady", "(Z)V", "clearData", C4Constants.LogDomain.DEFAULT, "jsonBody", C4Constants.LogDomain.DEFAULT, "close", "showLoader", "visible", "flowResult", "getConfig", "getData", "pageReady", "setData", "setCloseBehavior", "shouldShowClose", "shouldPreventBackButtonAction", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "openUrl", "url", "biometricsCheck", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface BaseBridge {
    void biometricsCheck(@NotNull String jsonBody);

    void clearData(@NotNull String jsonBody);

    void close();

    void flowResult(@NotNull String jsonBody);

    void getConfig(@NotNull String jsonBody);

    void getData(@NotNull String jsonBody);

    boolean isPageReady();

    void logout();

    void openUrl(@NotNull String url);

    void pageReady();

    void setCloseBehavior(boolean shouldShowClose, boolean shouldPreventBackButtonAction);

    void setData(@NotNull String jsonBody);

    void setPageReady(boolean z);

    void showLoader(boolean visible);
}
