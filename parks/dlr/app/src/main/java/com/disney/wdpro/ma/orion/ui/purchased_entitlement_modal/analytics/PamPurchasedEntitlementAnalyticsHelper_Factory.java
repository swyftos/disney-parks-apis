package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementAnalyticsHelper_Factory implements tk0.e<PamPurchasedEntitlementAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final j<x> timeProvider;

    private PamPurchasedEntitlementAnalyticsHelper_Factory(j<k> jVar, j<x> jVar2, j<OrionGlobalCtaAnalyticsHelper> jVar3, j<MAParkAppConfiguration> jVar4) {
        this.analyticsHelperProvider = jVar;
        this.timeProvider = jVar2;
        this.globalCtaAnalyticsHelperProvider = jVar3;
        this.maParkAppConfigurationProvider = jVar4;
    }

    public static PamPurchasedEntitlementAnalyticsHelper_Factory create(j<k> jVar, j<x> jVar2, j<OrionGlobalCtaAnalyticsHelper> jVar3, j<MAParkAppConfiguration> jVar4) {
        return new PamPurchasedEntitlementAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static PamPurchasedEntitlementAnalyticsHelper newInstance(k kVar, x xVar, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper, MAParkAppConfiguration mAParkAppConfiguration) {
        return new PamPurchasedEntitlementAnalyticsHelper(kVar, xVar, orionGlobalCtaAnalyticsHelper, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedEntitlementAnalyticsHelper m793get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get());
    }
}
