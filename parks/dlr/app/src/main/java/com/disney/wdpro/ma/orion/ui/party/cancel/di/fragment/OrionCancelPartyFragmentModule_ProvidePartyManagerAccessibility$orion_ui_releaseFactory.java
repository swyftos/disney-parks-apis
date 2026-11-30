package com.disney.wdpro.ma.orion.ui.party.cancel.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory implements e<OrionPartyManagerAccessibility> {
    private final OrionCancelPartyFragmentModule module;
    private final j<OrionCancelPartyManager> partyManagerProvider;

    private OrionCancelPartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule, j<OrionCancelPartyManager> jVar) {
        this.module = orionCancelPartyFragmentModule;
        this.partyManagerProvider = jVar;
    }

    public static OrionCancelPartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory create(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule, j<OrionCancelPartyManager> jVar) {
        return new OrionCancelPartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(orionCancelPartyFragmentModule, jVar);
    }

    public static OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule, OrionCancelPartyManager orionCancelPartyManager) {
        return (OrionPartyManagerAccessibility) i.e(orionCancelPartyFragmentModule.providePartyManagerAccessibility$orion_ui_release(orionCancelPartyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManagerAccessibility m612get() {
        return providePartyManagerAccessibility$orion_ui_release(this.module, (OrionCancelPartyManager) this.partyManagerProvider.get());
    }
}
