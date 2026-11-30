package com.disney.wdpro.ma.support.images.url;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MAImageUrlLoader_Factory implements Factory<MAImageUrlLoader> {
    private final Provider<MADrawableFactoryProvider> drawableFactoryProvider;

    public MAImageUrlLoader_Factory(Provider<MADrawableFactoryProvider> provider) {
        this.drawableFactoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public MAImageUrlLoader get() {
        return newInstance(this.drawableFactoryProvider.get());
    }

    public static MAImageUrlLoader_Factory create(Provider<MADrawableFactoryProvider> provider) {
        return new MAImageUrlLoader_Factory(provider);
    }

    public static MAImageUrlLoader newInstance(MADrawableFactoryProvider mADrawableFactoryProvider) {
        return new MAImageUrlLoader(mADrawableFactoryProvider);
    }
}
