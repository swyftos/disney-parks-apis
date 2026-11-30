package com.disney.wdpro.profile_ui.wallet;

import com.disney.wdpro.analytics.k;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "eventType", "", "contextData", "", "logEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "error", "logError", "(Ljava/lang/String;)V", "logDone", "()V", "Lcom/disney/wdpro/analytics/k;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalletWebAnalytics {

    @NotNull
    public static final String ACCOUNT = "ACCOUNT";

    @NotNull
    public static final String ERROR_KEY = "error";

    @NotNull
    public static final String STATUS_CLOSE = "close";

    @NotNull
    private final k analyticsHelper;

    @Inject
    public WalletWebAnalytics(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    public final void logDone() {
        this.analyticsHelper.b(HybridPaymentsEvents.ACCOUNT_PAYMENT_DONE, MapsKt.emptyMap());
    }

    public final void logError(@Nullable String error) {
        this.analyticsHelper.b(HybridPaymentsEvents.ACCOUNT_PAYMENT_ERROR, MapsKt.mapOf(TuplesKt.to("error", error)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void logEvent(@Nullable String eventType, @Nullable Map<String, ? extends Object> contextData) {
        Map mapEmptyMap = (Map) (contextData != null ? contextData.get(ACCOUNT) : null);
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
        if (eventType != null) {
            switch (eventType.hashCode()) {
                case -2120807319:
                    if (eventType.equals(WalletUIEvents.ACCOUNT_MAKE_DEFAULT_PAYMENT)) {
                        this.analyticsHelper.b(HybridPaymentsEvents.ACCOUNT_PAYMENT_MAKE_DEFAULT, MapsKt.emptyMap());
                        break;
                    }
                    break;
                case -1815199710:
                    if (eventType.equals(WalletUIEvents.ACCOUNT_SAVE_NEW_PAYMENT_TYPE)) {
                        this.analyticsHelper.b(HybridPaymentsEvents.ACCOUNT_PAYMENT_ADD_CONFIRM, MapsKt.emptyMap());
                        break;
                    }
                    break;
                case -998631178:
                    if (eventType.equals(WalletUIEvents.ACCOUNT_ADD_PAYMENT)) {
                        this.analyticsHelper.b(Intrinsics.areEqual(STATUS_CLOSE, str) ? HybridPaymentsEvents.ACCOUNT_PAYMENT_ADD_CANCEL : HybridPaymentsEvents.ACCOUNT_PAYMENT_ADD, MapsKt.emptyMap());
                        break;
                    }
                    break;
                case -52869728:
                    if (eventType.equals(WalletUIEvents.ACCOUNT_SAVE_EDITED_PAYMENT)) {
                        this.analyticsHelper.b(HybridPaymentsEvents.ACCOUNT_PAYMENT_EDIT_CONFIRM, MapsKt.emptyMap());
                        break;
                    }
                    break;
                case 419749828:
                    if (eventType.equals(WalletUIEvents.ACCOUNT_DELETE_PAYMENT)) {
                        this.analyticsHelper.b(HybridPaymentsEvents.ACCOUNT_PAYMENT_REMOVE, MapsKt.emptyMap());
                        break;
                    }
                    break;
                case 1467314595:
                    if (eventType.equals(WalletUIEvents.ACCOUNT_EDIT_PAYMENT)) {
                        this.analyticsHelper.b(Intrinsics.areEqual(STATUS_CLOSE, str) ? HybridPaymentsEvents.ACCOUNT_PAYMENT_EDIT_PAYMENT_CANCEL : HybridPaymentsEvents.ACCOUNT_PAYMENT_EDIT, MapsKt.emptyMap());
                        break;
                    }
                    break;
            }
        }
    }
}
