package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsModule_ProvideSwitchWithLoaderColorsFactory implements Factory<MASwitchWithLoader.MASwitchColors> {
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideSwitchWithLoaderColorsFactory(ManagementOptionsModule managementOptionsModule) {
        this.module = managementOptionsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MASwitchWithLoader.MASwitchColors m995get() {
        return provideSwitchWithLoaderColors(this.module);
    }

    public static ManagementOptionsModule_ProvideSwitchWithLoaderColorsFactory create(ManagementOptionsModule managementOptionsModule) {
        return new ManagementOptionsModule_ProvideSwitchWithLoaderColorsFactory(managementOptionsModule);
    }

    public static MASwitchWithLoader.MASwitchColors provideSwitchWithLoaderColors(ManagementOptionsModule managementOptionsModule) {
        return (MASwitchWithLoader.MASwitchColors) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideSwitchWithLoaderColors());
    }
}
