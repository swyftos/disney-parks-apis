package com.disney.wdpro.ma.support.assets.view.factory;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MADefaultAssetTypeRendererFactory_Factory implements Factory<MADefaultAssetTypeRendererFactory> {
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<MACrossFadeAnimator> crossFadeAnimatorProvider;
    private final Provider<MAImageLoader> imageLoaderProvider;

    public MADefaultAssetTypeRendererFactory_Factory(Provider<MAImageLoader> provider, Provider<CrashHelper> provider2, Provider<MACrossFadeAnimator> provider3) {
        this.imageLoaderProvider = provider;
        this.crashHelperProvider = provider2;
        this.crossFadeAnimatorProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetTypeRendererFactory m9766get() {
        return newInstance((MAImageLoader) this.imageLoaderProvider.get(), (CrashHelper) this.crashHelperProvider.get(), (MACrossFadeAnimator) this.crossFadeAnimatorProvider.get());
    }

    public static MADefaultAssetTypeRendererFactory_Factory create(Provider<MAImageLoader> provider, Provider<CrashHelper> provider2, Provider<MACrossFadeAnimator> provider3) {
        return new MADefaultAssetTypeRendererFactory_Factory(provider, provider2, provider3);
    }

    public static MADefaultAssetTypeRendererFactory newInstance(MAImageLoader mAImageLoader, CrashHelper crashHelper, MACrossFadeAnimator mACrossFadeAnimator) {
        return new MADefaultAssetTypeRendererFactory(mAImageLoader, crashHelper, mACrossFadeAnimator);
    }
}
