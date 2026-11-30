package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeAssetsModule_ProvideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_releaseFactory implements Factory<MAImageLoader> {
    private final Provider<MADefaultImageLoader> defaultLoaderProvider;
    private final HawkeyeAssetsModule module;

    private HawkeyeAssetsModule_ProvideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_releaseFactory(HawkeyeAssetsModule hawkeyeAssetsModule, Provider<MADefaultImageLoader> provider) {
        this.module = hawkeyeAssetsModule;
        this.defaultLoaderProvider = provider;
    }

    @Override // javax.inject.Provider
    public MAImageLoader get() {
        return provideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_release(this.module, this.defaultLoaderProvider.get());
    }

    public static HawkeyeAssetsModule_ProvideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_releaseFactory create(HawkeyeAssetsModule hawkeyeAssetsModule, Provider<MADefaultImageLoader> provider) {
        return new HawkeyeAssetsModule_ProvideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_releaseFactory(hawkeyeAssetsModule, provider);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_release(HawkeyeAssetsModule hawkeyeAssetsModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) Preconditions.checkNotNullFromProvides(hawkeyeAssetsModule.provideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_release(mADefaultImageLoader));
    }
}
