package com.disney.wdpro.ma.das.ui.navigation.di;

import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasNavigationModule_ProvideDasNavigationMachineProviderFactory implements e<DasNavigationMachineProvider> {
    private final DasNavigationModule module;

    private DasNavigationModule_ProvideDasNavigationMachineProviderFactory(DasNavigationModule dasNavigationModule) {
        this.module = dasNavigationModule;
    }

    public static DasNavigationModule_ProvideDasNavigationMachineProviderFactory create(DasNavigationModule dasNavigationModule) {
        return new DasNavigationModule_ProvideDasNavigationMachineProviderFactory(dasNavigationModule);
    }

    public static DasNavigationMachineProvider provideDasNavigationMachineProvider(DasNavigationModule dasNavigationModule) {
        return (DasNavigationMachineProvider) i.e(dasNavigationModule.provideDasNavigationMachineProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasNavigationMachineProvider m224get() {
        return provideDasNavigationMachineProvider(this.module);
    }
}
