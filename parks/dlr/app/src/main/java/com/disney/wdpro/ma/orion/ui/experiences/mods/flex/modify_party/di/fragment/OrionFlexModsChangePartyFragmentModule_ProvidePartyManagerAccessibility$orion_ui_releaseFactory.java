package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory implements e<OrionPartyManagerAccessibility> {
    private final OrionFlexModsChangePartyFragmentModule module;
    private final j<OrionPartyManager> partyManagerProvider;

    private OrionFlexModsChangePartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, j<OrionPartyManager> jVar) {
        this.module = orionFlexModsChangePartyFragmentModule;
        this.partyManagerProvider = jVar;
    }

    public static OrionFlexModsChangePartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory create(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, j<OrionPartyManager> jVar) {
        return new OrionFlexModsChangePartyFragmentModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(orionFlexModsChangePartyFragmentModule, jVar);
    }

    public static OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, OrionPartyManager orionPartyManager) {
        return (OrionPartyManagerAccessibility) i.e(orionFlexModsChangePartyFragmentModule.providePartyManagerAccessibility$orion_ui_release(orionPartyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManagerAccessibility m346get() {
        return providePartyManagerAccessibility$orion_ui_release(this.module, (OrionPartyManager) this.partyManagerProvider.get());
    }
}
