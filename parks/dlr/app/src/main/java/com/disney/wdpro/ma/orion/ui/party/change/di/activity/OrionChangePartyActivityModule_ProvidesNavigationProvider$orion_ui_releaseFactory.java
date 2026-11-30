package com.disney.wdpro.ma.orion.ui.party.change.di.activity;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory implements e<ScreenNavigationHelper> {
    private final OrionChangePartyActivityModule module;

    private OrionChangePartyActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        this.module = orionChangePartyActivityModule;
    }

    public static OrionChangePartyActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory create(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        return new OrionChangePartyActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(orionChangePartyActivityModule);
    }

    public static ScreenNavigationHelper providesNavigationProvider$orion_ui_release(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        return (ScreenNavigationHelper) i.e(orionChangePartyActivityModule.providesNavigationProvider$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m626get() {
        return providesNavigationProvider$orion_ui_release(this.module);
    }
}
