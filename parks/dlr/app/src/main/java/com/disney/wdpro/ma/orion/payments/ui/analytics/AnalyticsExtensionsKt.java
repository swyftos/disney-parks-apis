package com.disney.wdpro.ma.orion.payments.ui.analytics;

import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"getEVar36", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;", "orion-payments_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsExtensionsKt {
    @NotNull
    public static final String getEVar36(@NotNull OrionPaymentFacilityInfo orionPaymentFacilityInfo) {
        Intrinsics.checkNotNullParameter(orionPaymentFacilityInfo, "<this>");
        return "eVar36=" + (orionPaymentFacilityInfo.isPreferred() ? "custom" : "default") + ":" + orionPaymentFacilityInfo.getType();
    }
}
