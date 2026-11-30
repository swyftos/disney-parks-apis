package com.disney.wdpro.ma.orion.ui.party.confirm.v2.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyGO2FragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory implements e<OrionPartyManagerAccessibility> {
    private final OrionConfirmPartyGO2FragmentModule module;
    private final j<OrionPartyManager> partyManagerProvider;

    private OrionConfirmPartyGO2FragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<OrionPartyManager> jVar) {
        this.module = orionConfirmPartyGO2FragmentModule;
        this.partyManagerProvider = jVar;
    }

    public static OrionConfirmPartyGO2FragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory create(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<OrionPartyManager> jVar) {
        return new OrionConfirmPartyGO2FragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(orionConfirmPartyGO2FragmentModule, jVar);
    }

    public static OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, OrionPartyManager orionPartyManager) {
        return (OrionPartyManagerAccessibility) i.e(orionConfirmPartyGO2FragmentModule.providePartyManagerAccessibility$orion_ui_release(orionPartyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManagerAccessibility m697get() {
        return providePartyManagerAccessibility$orion_ui_release(this.module, (OrionPartyManager) this.partyManagerProvider.get());
    }
}
