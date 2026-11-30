package com.disney.wdpro.ma.orion.ui.pricing_segments.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.product_string_providers.OrionPricingSegmentsScreenProductStringProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPricingSegmentsAnalyticsHelper_Factory implements e<MAPricingSegmentsAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<OrionPricingSegmentsScreenProductStringProvider> productStringProvider;
    private final j<x> timeProvider;

    private MAPricingSegmentsAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2, j<x> jVar3, j<OrionPricingSegmentsScreenProductStringProvider> jVar4) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
        this.productStringProvider = jVar4;
    }

    public static MAPricingSegmentsAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2, j<x> jVar3, j<OrionPricingSegmentsScreenProductStringProvider> jVar4) {
        return new MAPricingSegmentsAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MAPricingSegmentsAnalyticsHelper newInstance(String str, k kVar, x xVar, OrionPricingSegmentsScreenProductStringProvider orionPricingSegmentsScreenProductStringProvider) {
        return new MAPricingSegmentsAnalyticsHelper(str, kVar, xVar, orionPricingSegmentsScreenProductStringProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPricingSegmentsAnalyticsHelper m727get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (OrionPricingSegmentsScreenProductStringProvider) this.productStringProvider.get());
    }
}
