package com.disney.wdpro.ma.orion.ui.pam.jam.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamAnalyticsHelper_Factory implements e<OrionPamJamAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private OrionPamJamAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2, j<MAParkAppConfiguration> jVar3) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static OrionPamJamAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2, j<MAParkAppConfiguration> jVar3) {
        return new OrionPamJamAnalyticsHelper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionPamJamAnalyticsHelper newInstance(String str, k kVar, MAParkAppConfiguration mAParkAppConfiguration) {
        return new OrionPamJamAnalyticsHelper(str, kVar, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamJamAnalyticsHelper m553get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
