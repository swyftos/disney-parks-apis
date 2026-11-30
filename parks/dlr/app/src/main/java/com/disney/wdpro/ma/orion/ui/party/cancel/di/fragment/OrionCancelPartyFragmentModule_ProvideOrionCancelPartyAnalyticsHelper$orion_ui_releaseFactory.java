package com.disney.wdpro.ma.orion.ui.party.cancel.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyFragmentModule_ProvideOrionCancelPartyAnalyticsHelper$orion_ui_releaseFactory implements e<OrionCancelPartyAnalyticsHelper> {
    private final j<OrionCancelPartyAnalyticsHelperImpl> helperProvider;
    private final OrionCancelPartyFragmentModule module;

    private OrionCancelPartyFragmentModule_ProvideOrionCancelPartyAnalyticsHelper$orion_ui_releaseFactory(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule, j<OrionCancelPartyAnalyticsHelperImpl> jVar) {
        this.module = orionCancelPartyFragmentModule;
        this.helperProvider = jVar;
    }

    public static OrionCancelPartyFragmentModule_ProvideOrionCancelPartyAnalyticsHelper$orion_ui_releaseFactory create(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule, j<OrionCancelPartyAnalyticsHelperImpl> jVar) {
        return new OrionCancelPartyFragmentModule_ProvideOrionCancelPartyAnalyticsHelper$orion_ui_releaseFactory(orionCancelPartyFragmentModule, jVar);
    }

    public static OrionCancelPartyAnalyticsHelper provideOrionCancelPartyAnalyticsHelper$orion_ui_release(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule, OrionCancelPartyAnalyticsHelperImpl orionCancelPartyAnalyticsHelperImpl) {
        return (OrionCancelPartyAnalyticsHelper) i.e(orionCancelPartyFragmentModule.provideOrionCancelPartyAnalyticsHelper$orion_ui_release(orionCancelPartyAnalyticsHelperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCancelPartyAnalyticsHelper m610get() {
        return provideOrionCancelPartyAnalyticsHelper$orion_ui_release(this.module, (OrionCancelPartyAnalyticsHelperImpl) this.helperProvider.get());
    }
}
