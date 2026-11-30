package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory implements Factory<MAAssetTypeRendererFactory> {
    private final Provider<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final HawkeyeAssetsModule module;

    private HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory(HawkeyeAssetsModule hawkeyeAssetsModule, Provider<MADefaultAssetTypeRendererFactory> provider) {
        this.module = hawkeyeAssetsModule;
        this.defaultRenderersFactoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public MAAssetTypeRendererFactory get() {
        return provideAssetTypeRendererFactory$dcl_magicband_plus_release(this.module, this.defaultRenderersFactoryProvider.get());
    }

    public static HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory create(HawkeyeAssetsModule hawkeyeAssetsModule, Provider<MADefaultAssetTypeRendererFactory> provider) {
        return new HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory(hawkeyeAssetsModule, provider);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$dcl_magicband_plus_release(HawkeyeAssetsModule hawkeyeAssetsModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) Preconditions.checkNotNullFromProvides(hawkeyeAssetsModule.provideAssetTypeRendererFactory$dcl_magicband_plus_release(mADefaultAssetTypeRendererFactory));
    }
}
