package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultPartyCommonTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyCommonTextReplacementHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionPartyCommonTextReplacementHelper$orion_ui_releaseFactory implements e<OrionPartyCommonTextReplacementHelper> {
    private final j<OrionDefaultPartyCommonTextReplacementHelper> helperProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionPartyCommonTextReplacementHelper$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionDefaultPartyCommonTextReplacementHelper> jVar) {
        this.module = orionPartyFragmentCommonsModule;
        this.helperProvider = jVar;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionPartyCommonTextReplacementHelper$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionDefaultPartyCommonTextReplacementHelper> jVar) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionPartyCommonTextReplacementHelper$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar);
    }

    public static OrionPartyCommonTextReplacementHelper provideOrionPartyCommonTextReplacementHelper$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, OrionDefaultPartyCommonTextReplacementHelper orionDefaultPartyCommonTextReplacementHelper) {
        return (OrionPartyCommonTextReplacementHelper) i.e(orionPartyFragmentCommonsModule.provideOrionPartyCommonTextReplacementHelper$orion_ui_release(orionDefaultPartyCommonTextReplacementHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyCommonTextReplacementHelper m663get() {
        return provideOrionPartyCommonTextReplacementHelper$orion_ui_release(this.module, (OrionDefaultPartyCommonTextReplacementHelper) this.helperProvider.get());
    }
}
