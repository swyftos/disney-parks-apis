package com.disney.wdpro.ma.orion.ui.party.change.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory implements e<OrionPartyManagerAccessibility> {
    private final OrionChangePartyFragmentModule module;
    private final j<OrionPartyManager> partyManagerProvider;

    private OrionChangePartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(OrionChangePartyFragmentModule orionChangePartyFragmentModule, j<OrionPartyManager> jVar) {
        this.module = orionChangePartyFragmentModule;
        this.partyManagerProvider = jVar;
    }

    public static OrionChangePartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory create(OrionChangePartyFragmentModule orionChangePartyFragmentModule, j<OrionPartyManager> jVar) {
        return new OrionChangePartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(orionChangePartyFragmentModule, jVar);
    }

    public static OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(OrionChangePartyFragmentModule orionChangePartyFragmentModule, OrionPartyManager orionPartyManager) {
        return (OrionPartyManagerAccessibility) i.e(orionChangePartyFragmentModule.providePartyManagerAccessibility$orion_ui_release(orionPartyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManagerAccessibility m633get() {
        return providePartyManagerAccessibility$orion_ui_release(this.module, (OrionPartyManager) this.partyManagerProvider.get());
    }
}
