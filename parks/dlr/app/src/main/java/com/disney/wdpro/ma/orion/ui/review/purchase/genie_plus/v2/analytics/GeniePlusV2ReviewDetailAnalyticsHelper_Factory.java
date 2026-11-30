package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class GeniePlusV2ReviewDetailAnalyticsHelper_Factory implements tk0.e<GeniePlusV2ReviewDetailAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<GeniePlusV2ReviewDetailMultiProductStringHelper> multiProductStringHelperProvider;
    private final j<GeniePlusV2ReviewDetailProductStringHelper> productStringHelperProvider;
    private final j<x> timeProvider;

    private GeniePlusV2ReviewDetailAnalyticsHelper_Factory(j<GeniePlusV2ReviewDetailProductStringHelper> jVar, j<GeniePlusV2ReviewDetailMultiProductStringHelper> jVar2, j<x> jVar3, j<String> jVar4, j<k> jVar5) {
        this.productStringHelperProvider = jVar;
        this.multiProductStringHelperProvider = jVar2;
        this.timeProvider = jVar3;
        this.callingClassProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
    }

    public static GeniePlusV2ReviewDetailAnalyticsHelper_Factory create(j<GeniePlusV2ReviewDetailProductStringHelper> jVar, j<GeniePlusV2ReviewDetailMultiProductStringHelper> jVar2, j<x> jVar3, j<String> jVar4, j<k> jVar5) {
        return new GeniePlusV2ReviewDetailAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static GeniePlusV2ReviewDetailAnalyticsHelper newInstance(GeniePlusV2ReviewDetailProductStringHelper geniePlusV2ReviewDetailProductStringHelper, GeniePlusV2ReviewDetailMultiProductStringHelper geniePlusV2ReviewDetailMultiProductStringHelper, x xVar, String str, k kVar) {
        return new GeniePlusV2ReviewDetailAnalyticsHelper(geniePlusV2ReviewDetailProductStringHelper, geniePlusV2ReviewDetailMultiProductStringHelper, xVar, str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2ReviewDetailAnalyticsHelper m853get() {
        return newInstance((GeniePlusV2ReviewDetailProductStringHelper) this.productStringHelperProvider.get(), (GeniePlusV2ReviewDetailMultiProductStringHelper) this.multiProductStringHelperProvider.get(), (x) this.timeProvider.get(), (String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
