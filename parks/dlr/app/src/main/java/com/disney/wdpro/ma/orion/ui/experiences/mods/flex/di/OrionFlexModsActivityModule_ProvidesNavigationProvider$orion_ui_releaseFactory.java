package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory implements e<ScreenNavigationHelper> {
    private final OrionFlexModsActivityModule module;

    private OrionFlexModsActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(OrionFlexModsActivityModule orionFlexModsActivityModule) {
        this.module = orionFlexModsActivityModule;
    }

    public static OrionFlexModsActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory create(OrionFlexModsActivityModule orionFlexModsActivityModule) {
        return new OrionFlexModsActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(orionFlexModsActivityModule);
    }

    public static ScreenNavigationHelper providesNavigationProvider$orion_ui_release(OrionFlexModsActivityModule orionFlexModsActivityModule) {
        return (ScreenNavigationHelper) i.e(orionFlexModsActivityModule.providesNavigationProvider$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m309get() {
        return providesNavigationProvider$orion_ui_release(this.module);
    }
}
