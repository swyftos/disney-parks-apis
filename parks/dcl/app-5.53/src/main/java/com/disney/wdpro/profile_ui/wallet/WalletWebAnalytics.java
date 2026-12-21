package com.disney.wdpro.profile_ui.wallet;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.dlog.DLog;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalletWebAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tJ&\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "logDone", "", "logError", "error", "", "logEvent", "eventType", "contextData", "", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class WalletWebAnalytics {
    private final AnalyticsHelper analyticsHelper;

    @Inject
    public WalletWebAnalytics(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void logEvent(String eventType, Map<String, ? extends Object> contextData) {
        Map mapEmptyMap = (Map) (contextData != null ? contextData.get("ACCOUNT") : null);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        String str = (String) mapEmptyMap.get("status");
        if (str == null) {
            str = "";
        }
        String str2 = (String) mapEmptyMap.get("error");
        String str3 = str2 != null ? str2 : "";
        if (str3.length() > 0) {
            logError(str3);
        }
        DLog.i(WalletWebAnalytics.class.getName() + ": " + eventType + " " + str, new Object[0]);
        if (eventType != null) {
            switch (eventType.hashCode()) {
                case -2120807319:
                    if (eventType.equals("ACCOUNT_MAKE_DEFAULT_PAYMENT")) {
                        this.analyticsHelper.trackAction("Account_Payment_MakeDefault", MapsKt.emptyMap());
                        break;
                    }
                    break;
                case -1815199710:
                    if (eventType.equals("ACCOUNT_SAVE_NEW_PAYMENT_TYPE")) {
                        this.analyticsHelper.trackAction("Account_Payment_AddPaymentConfirm", MapsKt.emptyMap());
                        break;
                    }
                    break;
                case -998631178:
                    if (eventType.equals("ACCOUNT_ADD_PAYMENT")) {
                        this.analyticsHelper.trackAction(Intrinsics.areEqual("close", str) ? "Account_Payment_AddPaymentCancel" : "Account_Payment_Add", MapsKt.emptyMap());
                        break;
                    }
                    break;
                case -52869728:
                    if (eventType.equals("ACCOUNT_SAVE_EDITED_PAYMENT")) {
                        this.analyticsHelper.trackAction("Account_Payment_EditPaymentConfirm", MapsKt.emptyMap());
                        break;
                    }
                    break;
                case 419749828:
                    if (eventType.equals("ACCOUNT_DELETE_PAYMENT")) {
                        this.analyticsHelper.trackAction("Account_Payment_Remove", MapsKt.emptyMap());
                        break;
                    }
                    break;
                case 1467314595:
                    if (eventType.equals("ACCOUNT_EDIT_PAYMENT")) {
                        this.analyticsHelper.trackAction(Intrinsics.areEqual("close", str) ? "Account_Payment_EditPaymentCancel" : "Account_Payment_Edit", MapsKt.emptyMap());
                        break;
                    }
                    break;
            }
        }
    }

    public final void logError(String error) {
        this.analyticsHelper.trackAction("Account_Payment_Error", MapsKt.mapOf(TuplesKt.to("error", error)));
    }

    public final void logDone() {
        this.analyticsHelper.trackAction("Account_Payment_Done", MapsKt.emptyMap());
    }
}
