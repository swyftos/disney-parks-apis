package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.Context;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsModule_ProvideResourceFactory implements Factory<ResourceProvider> {
    private final Provider<Context> contextProvider;
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideResourceFactory(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        this.module = managementOptionsModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResourceProvider m991get() {
        return provideResource(this.module, (Context) this.contextProvider.get());
    }

    public static ManagementOptionsModule_ProvideResourceFactory create(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        return new ManagementOptionsModule_ProvideResourceFactory(managementOptionsModule, provider);
    }

    public static ResourceProvider provideResource(ManagementOptionsModule managementOptionsModule, Context context) {
        return (ResourceProvider) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideResource(context));
    }
}
