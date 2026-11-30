package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectAnalyticsHelper_Factory implements e<OrionGeniePlusParkSelectAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<MAAnalyticsSearchDataFactory> dataFactoryProvider;
    private final j<OrionGeniePlusParkSelectProductStringHelper> multiProductStringHelperProvider;
    private final j<x> timeProvider;

    private OrionGeniePlusParkSelectAnalyticsHelper_Factory(j<OrionGeniePlusParkSelectProductStringHelper> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<x> jVar3, j<String> jVar4, j<k> jVar5) {
        this.multiProductStringHelperProvider = jVar;
        this.dataFactoryProvider = jVar2;
        this.timeProvider = jVar3;
        this.callingClassProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
    }

    public static OrionGeniePlusParkSelectAnalyticsHelper_Factory create(j<OrionGeniePlusParkSelectProductStringHelper> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<x> jVar3, j<String> jVar4, j<k> jVar5) {
        return new OrionGeniePlusParkSelectAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionGeniePlusParkSelectAnalyticsHelper newInstance(OrionGeniePlusParkSelectProductStringHelper orionGeniePlusParkSelectProductStringHelper, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, x xVar, String str, k kVar) {
        return new OrionGeniePlusParkSelectAnalyticsHelper(orionGeniePlusParkSelectProductStringHelper, mAAnalyticsSearchDataFactory, xVar, str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusParkSelectAnalyticsHelper m760get() {
        return newInstance((OrionGeniePlusParkSelectProductStringHelper) this.multiProductStringHelperProvider.get(), (MAAnalyticsSearchDataFactory) this.dataFactoryProvider.get(), (x) this.timeProvider.get(), (String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
