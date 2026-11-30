package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultPartyNotEligibleGuestTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyNotEligibleGuestTextReplacementHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionPartyNotEligibleGuestTextReplacementHelper$orion_ui_releaseFactory implements e<OrionPartyNotEligibleGuestTextReplacementHelper> {
    private final j<OrionDefaultPartyNotEligibleGuestTextReplacementHelper> helperProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionPartyNotEligibleGuestTextReplacementHelper$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionDefaultPartyNotEligibleGuestTextReplacementHelper> jVar) {
        this.module = orionPartyFragmentCommonsModule;
        this.helperProvider = jVar;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionPartyNotEligibleGuestTextReplacementHelper$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionDefaultPartyNotEligibleGuestTextReplacementHelper> jVar) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionPartyNotEligibleGuestTextReplacementHelper$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar);
    }

    public static OrionPartyNotEligibleGuestTextReplacementHelper provideOrionPartyNotEligibleGuestTextReplacementHelper$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, OrionDefaultPartyNotEligibleGuestTextReplacementHelper orionDefaultPartyNotEligibleGuestTextReplacementHelper) {
        return (OrionPartyNotEligibleGuestTextReplacementHelper) i.e(orionPartyFragmentCommonsModule.provideOrionPartyNotEligibleGuestTextReplacementHelper$orion_ui_release(orionDefaultPartyNotEligibleGuestTextReplacementHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyNotEligibleGuestTextReplacementHelper m666get() {
        return provideOrionPartyNotEligibleGuestTextReplacementHelper$orion_ui_release(this.module, (OrionDefaultPartyNotEligibleGuestTextReplacementHelper) this.helperProvider.get());
    }
}
