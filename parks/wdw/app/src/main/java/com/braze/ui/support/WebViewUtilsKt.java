package com.braze.ui.support;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import ba.e;
import ba.h;
import com.braze.support.BrazeLogger;
import com.braze.ui.support.WebViewUtilsKt;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"TAG", ResidentOffersDataFactory.EMPTY_STRING, "setWebViewSettings", ResidentOffersDataFactory.EMPTY_STRING, "settings", "Landroid/webkit/WebSettings;", "context", "Landroid/content/Context;", "android-sdk-ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WebViewUtilsKt {

    @NotNull
    private static final String TAG = BrazeLogger.INSTANCE.getBrazeLogTag("WebViewUtils");

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @SuppressLint({"SetJavaScriptEnabled"})
    public static final void setWebViewSettings(@NotNull WebSettings webSettings, @NotNull Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(webSettings, "settings");
        Intrinsics.checkNotNullParameter(context, "context");
        webSettings.setJavaScriptEnabled(true);
        webSettings.setUseWideViewPort(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setDisplayZoomControls(false);
        webSettings.setDomStorageEnabled(true);
        webSettings.setAllowFileAccess(false);
        try {
            if (h.a("FORCE_DARK") && ViewUtils.isDeviceInNightMode(context)) {
                e.b(webSettings, 2);
            }
            if (h.a("FORCE_DARK_STRATEGY")) {
                e.c(webSettings, 1);
            }
        } catch (Throwable th2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, th2, false, new Function0() { // from class: sg.l
                public final Object invoke() {
                    return WebViewUtilsKt.setWebViewSettings$lambda$0();
                }
            }, 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setWebViewSettings$lambda$0() {
        return "Failed to set dark mode WebView settings.";
    }
}
