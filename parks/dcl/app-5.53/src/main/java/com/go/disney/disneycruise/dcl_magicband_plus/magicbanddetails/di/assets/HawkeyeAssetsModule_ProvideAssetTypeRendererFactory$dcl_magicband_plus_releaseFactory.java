package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory implements Factory<MAAssetTypeRendererFactory> {
    private final Provider<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final HawkeyeAssetsModule module;

    private HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory(HawkeyeAssetsModule hawkeyeAssetsModule, Provider<MADefaultAssetTypeRendererFactory> provider) {
        this.module = hawkeyeAssetsModule;
        this.defaultRenderersFactoryProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m968get() {
        return provideAssetTypeRendererFactory$dcl_magicband_plus_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }

    public static HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory create(HawkeyeAssetsModule hawkeyeAssetsModule, Provider<MADefaultAssetTypeRendererFactory> provider) {
        return new HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory(hawkeyeAssetsModule, provider);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$dcl_magicband_plus_release(HawkeyeAssetsModule hawkeyeAssetsModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) Preconditions.checkNotNullFromProvides(hawkeyeAssetsModule.provideAssetTypeRendererFactory$dcl_magicband_plus_release(mADefaultAssetTypeRendererFactory));
    }
}
