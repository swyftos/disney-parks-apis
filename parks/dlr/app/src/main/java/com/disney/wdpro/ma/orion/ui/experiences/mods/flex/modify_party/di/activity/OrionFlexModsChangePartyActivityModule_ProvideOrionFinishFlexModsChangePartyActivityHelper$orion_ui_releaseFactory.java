package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFinishFlexModsChangePartyActivityHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyActivityModule_ProvideOrionFinishFlexModsChangePartyActivityHelper$orion_ui_releaseFactory implements e<OrionFinishFlexModsChangePartyActivityHelper> {
    private final OrionFlexModsChangePartyActivityModule module;

    private OrionFlexModsChangePartyActivityModule_ProvideOrionFinishFlexModsChangePartyActivityHelper$orion_ui_releaseFactory(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule) {
        this.module = orionFlexModsChangePartyActivityModule;
    }

    public static OrionFlexModsChangePartyActivityModule_ProvideOrionFinishFlexModsChangePartyActivityHelper$orion_ui_releaseFactory create(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule) {
        return new OrionFlexModsChangePartyActivityModule_ProvideOrionFinishFlexModsChangePartyActivityHelper$orion_ui_releaseFactory(orionFlexModsChangePartyActivityModule);
    }

    public static OrionFinishFlexModsChangePartyActivityHelper provideOrionFinishFlexModsChangePartyActivityHelper$orion_ui_release(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule) {
        return (OrionFinishFlexModsChangePartyActivityHelper) i.e(orionFlexModsChangePartyActivityModule.provideOrionFinishFlexModsChangePartyActivityHelper$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFinishFlexModsChangePartyActivityHelper m337get() {
        return provideOrionFinishFlexModsChangePartyActivityHelper$orion_ui_release(this.module);
    }
}
