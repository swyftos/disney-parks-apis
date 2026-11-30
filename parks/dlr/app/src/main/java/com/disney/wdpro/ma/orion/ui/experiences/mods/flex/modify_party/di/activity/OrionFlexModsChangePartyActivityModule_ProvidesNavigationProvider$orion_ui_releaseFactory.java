package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory implements e<ScreenNavigationHelper> {
    private final OrionFlexModsChangePartyActivityModule module;

    private OrionFlexModsChangePartyActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule) {
        this.module = orionFlexModsChangePartyActivityModule;
    }

    public static OrionFlexModsChangePartyActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory create(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule) {
        return new OrionFlexModsChangePartyActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(orionFlexModsChangePartyActivityModule);
    }

    public static ScreenNavigationHelper providesNavigationProvider$orion_ui_release(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule) {
        return (ScreenNavigationHelper) i.e(orionFlexModsChangePartyActivityModule.providesNavigationProvider$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m338get() {
        return providesNavigationProvider$orion_ui_release(this.module);
    }
}
