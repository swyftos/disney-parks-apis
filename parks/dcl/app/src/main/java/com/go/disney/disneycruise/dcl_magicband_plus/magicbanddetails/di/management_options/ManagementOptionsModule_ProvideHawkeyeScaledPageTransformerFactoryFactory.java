package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.HawkeyeScaledPageTransformerFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsModule_ProvideHawkeyeScaledPageTransformerFactoryFactory implements Factory<HawkeyeScaledPageTransformerFactory> {
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideHawkeyeScaledPageTransformerFactoryFactory(ManagementOptionsModule managementOptionsModule) {
        this.module = managementOptionsModule;
    }

    @Override // javax.inject.Provider
    public HawkeyeScaledPageTransformerFactory get() {
        return provideHawkeyeScaledPageTransformerFactory(this.module);
    }

    public static ManagementOptionsModule_ProvideHawkeyeScaledPageTransformerFactoryFactory create(ManagementOptionsModule managementOptionsModule) {
        return new ManagementOptionsModule_ProvideHawkeyeScaledPageTransformerFactoryFactory(managementOptionsModule);
    }

    public static HawkeyeScaledPageTransformerFactory provideHawkeyeScaledPageTransformerFactory(ManagementOptionsModule managementOptionsModule) {
        return (HawkeyeScaledPageTransformerFactory) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideHawkeyeScaledPageTransformerFactory());
    }
}
