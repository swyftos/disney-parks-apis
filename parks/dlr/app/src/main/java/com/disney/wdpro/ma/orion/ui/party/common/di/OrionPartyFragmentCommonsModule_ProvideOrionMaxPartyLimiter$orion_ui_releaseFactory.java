package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionMaxPartyLimiter$orion_ui_releaseFactory implements e<OrionMaxPartyLimiter> {
    private final j<OrionDefaultMaxPartyLimiter> maxPartyLimiterProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionMaxPartyLimiter$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionDefaultMaxPartyLimiter> jVar) {
        this.module = orionPartyFragmentCommonsModule;
        this.maxPartyLimiterProvider = jVar;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionMaxPartyLimiter$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionDefaultMaxPartyLimiter> jVar) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionMaxPartyLimiter$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar);
    }

    public static OrionMaxPartyLimiter provideOrionMaxPartyLimiter$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, OrionDefaultMaxPartyLimiter orionDefaultMaxPartyLimiter) {
        return (OrionMaxPartyLimiter) i.e(orionPartyFragmentCommonsModule.provideOrionMaxPartyLimiter$orion_ui_release(orionDefaultMaxPartyLimiter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionMaxPartyLimiter m661get() {
        return provideOrionMaxPartyLimiter$orion_ui_release(this.module, (OrionDefaultMaxPartyLimiter) this.maxPartyLimiterProvider.get());
    }
}
