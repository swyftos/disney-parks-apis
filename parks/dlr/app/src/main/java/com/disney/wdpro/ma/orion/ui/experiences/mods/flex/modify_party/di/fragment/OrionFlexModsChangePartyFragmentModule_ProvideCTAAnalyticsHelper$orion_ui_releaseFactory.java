package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics.OrionFlexModsChangePartyCTAsAnalyticsHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyFragmentModule_ProvideCTAAnalyticsHelper$orion_ui_releaseFactory implements e<OrionFlexModsChangePartyCTAsAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final OrionFlexModsChangePartyFragmentModule module;

    private OrionFlexModsChangePartyFragmentModule_ProvideCTAAnalyticsHelper$orion_ui_releaseFactory(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, j<k> jVar) {
        this.module = orionFlexModsChangePartyFragmentModule;
        this.analyticsHelperProvider = jVar;
    }

    public static OrionFlexModsChangePartyFragmentModule_ProvideCTAAnalyticsHelper$orion_ui_releaseFactory create(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, j<k> jVar) {
        return new OrionFlexModsChangePartyFragmentModule_ProvideCTAAnalyticsHelper$orion_ui_releaseFactory(orionFlexModsChangePartyFragmentModule, jVar);
    }

    public static OrionFlexModsChangePartyCTAsAnalyticsHelper provideCTAAnalyticsHelper$orion_ui_release(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, k kVar) {
        return (OrionFlexModsChangePartyCTAsAnalyticsHelper) i.e(orionFlexModsChangePartyFragmentModule.provideCTAAnalyticsHelper$orion_ui_release(kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsChangePartyCTAsAnalyticsHelper m341get() {
        return provideCTAAnalyticsHelper$orion_ui_release(this.module, (k) this.analyticsHelperProvider.get());
    }
}
