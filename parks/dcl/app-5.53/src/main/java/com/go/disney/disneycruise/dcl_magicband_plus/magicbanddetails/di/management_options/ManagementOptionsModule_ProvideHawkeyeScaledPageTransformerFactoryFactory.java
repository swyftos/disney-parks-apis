package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.HawkeyeScaledPageTransformerFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsModule_ProvideHawkeyeScaledPageTransformerFactoryFactory implements Factory<HawkeyeScaledPageTransformerFactory> {
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideHawkeyeScaledPageTransformerFactoryFactory(ManagementOptionsModule managementOptionsModule) {
        this.module = managementOptionsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeScaledPageTransformerFactory m987get() {
        return provideHawkeyeScaledPageTransformerFactory(this.module);
    }

    public static ManagementOptionsModule_ProvideHawkeyeScaledPageTransformerFactoryFactory create(ManagementOptionsModule managementOptionsModule) {
        return new ManagementOptionsModule_ProvideHawkeyeScaledPageTransformerFactoryFactory(managementOptionsModule);
    }

    public static HawkeyeScaledPageTransformerFactory provideHawkeyeScaledPageTransformerFactory(ManagementOptionsModule managementOptionsModule) {
        return (HawkeyeScaledPageTransformerFactory) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideHawkeyeScaledPageTransformerFactory());
    }
}
