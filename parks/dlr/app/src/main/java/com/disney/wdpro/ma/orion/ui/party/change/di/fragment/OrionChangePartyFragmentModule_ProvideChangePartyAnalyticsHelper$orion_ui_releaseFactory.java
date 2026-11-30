package com.disney.wdpro.ma.orion.ui.party.change.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsHelperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyFragmentModule_ProvideChangePartyAnalyticsHelper$orion_ui_releaseFactory implements e<OrionChangePartyAnalyticsHelper> {
    private final j<OrionChangePartyAnalyticsHelperImpl> analyticsHelperProvider;
    private final OrionChangePartyFragmentModule module;

    private OrionChangePartyFragmentModule_ProvideChangePartyAnalyticsHelper$orion_ui_releaseFactory(OrionChangePartyFragmentModule orionChangePartyFragmentModule, j<OrionChangePartyAnalyticsHelperImpl> jVar) {
        this.module = orionChangePartyFragmentModule;
        this.analyticsHelperProvider = jVar;
    }

    public static OrionChangePartyFragmentModule_ProvideChangePartyAnalyticsHelper$orion_ui_releaseFactory create(OrionChangePartyFragmentModule orionChangePartyFragmentModule, j<OrionChangePartyAnalyticsHelperImpl> jVar) {
        return new OrionChangePartyFragmentModule_ProvideChangePartyAnalyticsHelper$orion_ui_releaseFactory(orionChangePartyFragmentModule, jVar);
    }

    public static OrionChangePartyAnalyticsHelper provideChangePartyAnalyticsHelper$orion_ui_release(OrionChangePartyFragmentModule orionChangePartyFragmentModule, OrionChangePartyAnalyticsHelperImpl orionChangePartyAnalyticsHelperImpl) {
        return (OrionChangePartyAnalyticsHelper) i.e(orionChangePartyFragmentModule.provideChangePartyAnalyticsHelper$orion_ui_release(orionChangePartyAnalyticsHelperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChangePartyAnalyticsHelper m630get() {
        return provideChangePartyAnalyticsHelper$orion_ui_release(this.module, (OrionChangePartyAnalyticsHelperImpl) this.analyticsHelperProvider.get());
    }
}
