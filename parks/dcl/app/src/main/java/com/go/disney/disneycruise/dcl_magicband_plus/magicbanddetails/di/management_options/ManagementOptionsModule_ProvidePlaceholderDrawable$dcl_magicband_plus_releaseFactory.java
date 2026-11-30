package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.disney.wdpro.ma.support.images.MADrawable;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsModule_ProvidePlaceholderDrawable$dcl_magicband_plus_releaseFactory implements Factory<MADrawable> {
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvidePlaceholderDrawable$dcl_magicband_plus_releaseFactory(ManagementOptionsModule managementOptionsModule) {
        this.module = managementOptionsModule;
    }

    @Override // javax.inject.Provider
    public MADrawable get() {
        return providePlaceholderDrawable$dcl_magicband_plus_release(this.module);
    }

    public static ManagementOptionsModule_ProvidePlaceholderDrawable$dcl_magicband_plus_releaseFactory create(ManagementOptionsModule managementOptionsModule) {
        return new ManagementOptionsModule_ProvidePlaceholderDrawable$dcl_magicband_plus_releaseFactory(managementOptionsModule);
    }

    public static MADrawable providePlaceholderDrawable$dcl_magicband_plus_release(ManagementOptionsModule managementOptionsModule) {
        return (MADrawable) Preconditions.checkNotNullFromProvides(managementOptionsModule.providePlaceholderDrawable$dcl_magicband_plus_release());
    }
}
