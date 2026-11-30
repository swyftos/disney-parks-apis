package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.pam.jam.analytics.OrionPamJamAnalyticsHelper;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamPurchaseFragmentModule_ProvidePamJamAnalyticsHelper$orion_ui_releaseFactory implements e<OrionPamJamAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final OrionPamJamPurchaseFragmentModule module;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private OrionPamJamPurchaseFragmentModule_ProvidePamJamAnalyticsHelper$orion_ui_releaseFactory(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, j<String> jVar, j<k> jVar2, j<MAParkAppConfiguration> jVar3) {
        this.module = orionPamJamPurchaseFragmentModule;
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static OrionPamJamPurchaseFragmentModule_ProvidePamJamAnalyticsHelper$orion_ui_releaseFactory create(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, j<String> jVar, j<k> jVar2, j<MAParkAppConfiguration> jVar3) {
        return new OrionPamJamPurchaseFragmentModule_ProvidePamJamAnalyticsHelper$orion_ui_releaseFactory(orionPamJamPurchaseFragmentModule, jVar, jVar2, jVar3);
    }

    public static OrionPamJamAnalyticsHelper providePamJamAnalyticsHelper$orion_ui_release(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, String str, k kVar, MAParkAppConfiguration mAParkAppConfiguration) {
        return (OrionPamJamAnalyticsHelper) i.e(orionPamJamPurchaseFragmentModule.providePamJamAnalyticsHelper$orion_ui_release(str, kVar, mAParkAppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamJamAnalyticsHelper m563get() {
        return providePamJamAnalyticsHelper$orion_ui_release(this.module, (String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
