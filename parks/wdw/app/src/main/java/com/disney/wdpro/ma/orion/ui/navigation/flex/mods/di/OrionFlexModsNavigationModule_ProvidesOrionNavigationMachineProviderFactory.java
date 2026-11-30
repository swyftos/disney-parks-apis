package com.disney.wdpro.ma.orion.ui.navigation.flex.mods.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsNavigationModule_ProvidesOrionNavigationMachineProviderFactory implements e<OrionFlexModsNavigationMachineProvider> {
    private final OrionFlexModsNavigationModule module;

    private OrionFlexModsNavigationModule_ProvidesOrionNavigationMachineProviderFactory(OrionFlexModsNavigationModule orionFlexModsNavigationModule) {
        this.module = orionFlexModsNavigationModule;
    }

    public static OrionFlexModsNavigationModule_ProvidesOrionNavigationMachineProviderFactory create(OrionFlexModsNavigationModule orionFlexModsNavigationModule) {
        return new OrionFlexModsNavigationModule_ProvidesOrionNavigationMachineProviderFactory(orionFlexModsNavigationModule);
    }

    public static OrionFlexModsNavigationMachineProvider providesOrionNavigationMachineProvider(OrionFlexModsNavigationModule orionFlexModsNavigationModule) {
        return (OrionFlexModsNavigationMachineProvider) i.e(orionFlexModsNavigationModule.providesOrionNavigationMachineProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsNavigationMachineProvider m481get() {
        return providesOrionNavigationMachineProvider(this.module);
    }
}
