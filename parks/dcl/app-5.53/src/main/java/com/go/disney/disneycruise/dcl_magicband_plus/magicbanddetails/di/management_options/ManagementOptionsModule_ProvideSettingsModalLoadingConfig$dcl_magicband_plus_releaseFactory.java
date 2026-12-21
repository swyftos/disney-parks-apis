package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.Context;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsModule_ProvideSettingsModalLoadingConfig$dcl_magicband_plus_releaseFactory implements Factory<MALoaderLayout.Config> {
    private final Provider<Context> contextProvider;
    private final ManagementOptionsModule module;
    private final Provider<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private ManagementOptionsModule_ProvideSettingsModalLoadingConfig$dcl_magicband_plus_releaseFactory(ManagementOptionsModule managementOptionsModule, Provider<MAAssetTypeRendererFactory> provider, Provider<Context> provider2) {
        this.module = managementOptionsModule;
        this.rendererFactoryProvider = provider;
        this.contextProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALoaderLayout.Config m993get() {
        return provideSettingsModalLoadingConfig$dcl_magicband_plus_release(this.module, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (Context) this.contextProvider.get());
    }

    public static ManagementOptionsModule_ProvideSettingsModalLoadingConfig$dcl_magicband_plus_releaseFactory create(ManagementOptionsModule managementOptionsModule, Provider<MAAssetTypeRendererFactory> provider, Provider<Context> provider2) {
        return new ManagementOptionsModule_ProvideSettingsModalLoadingConfig$dcl_magicband_plus_releaseFactory(managementOptionsModule, provider, provider2);
    }

    public static MALoaderLayout.Config provideSettingsModalLoadingConfig$dcl_magicband_plus_release(ManagementOptionsModule managementOptionsModule, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, Context context) {
        return (MALoaderLayout.Config) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideSettingsModalLoadingConfig$dcl_magicband_plus_release(mAAssetTypeRendererFactory, context));
    }
}
