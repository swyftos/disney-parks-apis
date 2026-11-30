package com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.maps;

import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/maps/OrionOneClickTimerRanOutStartOverContextMap;", MAAnalyticsSList.EMPTY, "flow", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;)V", "getFlow", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "build", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOneClickTimerRanOutStartOverContextMap {

    @NotNull
    private final OrionPaymentAnalyticsConstants.FlowType flow;

    public OrionOneClickTimerRanOutStartOverContextMap(@NotNull OrionPaymentAnalyticsConstants.FlowType flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flow");
        this.flow = flowType;
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionPaymentAnalyticsConstants.LINK_CATEGORY_KEY, this.flow.getLinkCategory()), TuplesKt.to(OrionPaymentAnalyticsConstants.FLOW_NAME_KEY, this.flow.getFlowName())});
    }

    @NotNull
    public final OrionPaymentAnalyticsConstants.FlowType getFlow() {
        return this.flow;
    }
}
