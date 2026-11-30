package com.disney.wdpro.ma.orion.ui.party.confirm.v1.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartySelectionModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory implements e<OrionPartyManagerAccessibility> {
    private final OrionPartySelectionModule module;
    private final j<OrionPartyManager> partyManagerProvider;

    private OrionPartySelectionModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(OrionPartySelectionModule orionPartySelectionModule, j<OrionPartyManager> jVar) {
        this.module = orionPartySelectionModule;
        this.partyManagerProvider = jVar;
    }

    public static OrionPartySelectionModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory create(OrionPartySelectionModule orionPartySelectionModule, j<OrionPartyManager> jVar) {
        return new OrionPartySelectionModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(orionPartySelectionModule, jVar);
    }

    public static OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(OrionPartySelectionModule orionPartySelectionModule, OrionPartyManager orionPartyManager) {
        return (OrionPartyManagerAccessibility) i.e(orionPartySelectionModule.providePartyManagerAccessibility$orion_ui_release(orionPartyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManagerAccessibility m684get() {
        return providePartyManagerAccessibility$orion_ui_release(this.module, (OrionPartyManager) this.partyManagerProvider.get());
    }
}
