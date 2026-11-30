package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsModule_ProvideSwitchWithLoaderColorsFactory implements Factory<MASwitchWithLoader.MASwitchColors> {
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideSwitchWithLoaderColorsFactory(ManagementOptionsModule managementOptionsModule) {
        this.module = managementOptionsModule;
    }

    @Override // javax.inject.Provider
    public MASwitchWithLoader.MASwitchColors get() {
        return provideSwitchWithLoaderColors(this.module);
    }

    public static ManagementOptionsModule_ProvideSwitchWithLoaderColorsFactory create(ManagementOptionsModule managementOptionsModule) {
        return new ManagementOptionsModule_ProvideSwitchWithLoaderColorsFactory(managementOptionsModule);
    }

    public static MASwitchWithLoader.MASwitchColors provideSwitchWithLoaderColors(ManagementOptionsModule managementOptionsModule) {
        return (MASwitchWithLoader.MASwitchColors) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideSwitchWithLoaderColors());
    }
}
