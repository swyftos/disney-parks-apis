package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.daohybrid;

import android.content.Context;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/HybridUtils;", "", "<init>", "()V", "APP_PDF_PROVIDER", "", "SCRIPT_CALL_SHOULD_NATIVE_HANDLE_BUTTON_PRESSED", "PDF_DISPLAY_ERROR_JS_BRIDGE_STATUS", "convertJavaScriptParamsToMap", "", "params", "getPdfAuthority", "applicationContext", "Landroid/content/Context;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridUtils {

    @NotNull
    private static final String APP_PDF_PROVIDER = ".universalcheckoutprovider";

    @NotNull
    public static final HybridUtils INSTANCE = new HybridUtils();

    @NotNull
    public static final String PDF_DISPLAY_ERROR_JS_BRIDGE_STATUS = "CANCEL";

    @NotNull
    public static final String SCRIPT_CALL_SHOULD_NATIVE_HANDLE_BUTTON_PRESSED = "require('appkit-utilities/jsBridge/handlers').jsHandlers.shouldNativeHandleButtonPressed(\"%s\")";

    private HybridUtils() {
    }

    @Nullable
    public final Map<String, String> convertJavaScriptParamsToMap(@Nullable String params) {
        HashMap map = null;
        if (params != null) {
            if (params.length() == 0) {
                return null;
            }
            map = new HashMap();
            Iterator it = new Regex("&").split(params, 0).iterator();
            while (it.hasNext()) {
                List listSplit = new Regex(AnalyticsContextData.EQUALS_SYMBOL).split((String) it.next(), 0);
                map.put(listSplit.get(0), listSplit.get(1));
            }
        }
        return map;
    }

    @NotNull
    public final String getPdfAuthority(@NotNull Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        return applicationContext.getPackageName() + APP_PDF_PROVIDER;
    }
}
