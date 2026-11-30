package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionPartyEVar36Builder$orion_ui_releaseFactory implements e<OrionPartyEVarBuilder> {
    private final j<OrionPartyEVarBuilderImpl> implProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionPartyEVar36Builder$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionPartyEVarBuilderImpl> jVar) {
        this.module = orionPartyFragmentCommonsModule;
        this.implProvider = jVar;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionPartyEVar36Builder$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionPartyEVarBuilderImpl> jVar) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionPartyEVar36Builder$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar);
    }

    public static OrionPartyEVarBuilder provideOrionPartyEVar36Builder$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, OrionPartyEVarBuilderImpl orionPartyEVarBuilderImpl) {
        return (OrionPartyEVarBuilder) i.e(orionPartyFragmentCommonsModule.provideOrionPartyEVar36Builder$orion_ui_release(orionPartyEVarBuilderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyEVarBuilder m664get() {
        return provideOrionPartyEVar36Builder$orion_ui_release(this.module, (OrionPartyEVarBuilderImpl) this.implProvider.get());
    }
}
