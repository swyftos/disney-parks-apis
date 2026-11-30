package com.disney.wdpro.ma.orion.pam.payments.ui.analytics;

import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentFacilityInfo;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"getEVar36", "", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentFacilityInfo;", "orion-pam-payments_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsExtensionsKt {
    @NotNull
    public static final String getEVar36(@NotNull OrionPamPaymentFacilityInfo orionPamPaymentFacilityInfo) {
        Intrinsics.checkNotNullParameter(orionPamPaymentFacilityInfo, "<this>");
        return "eVar36=" + (orionPamPaymentFacilityInfo.isPreferred() ? "custom" : "default") + MyPlansAnalytics.COLON_SEPARATOR + orionPamPaymentFacilityInfo.getType();
    }
}
