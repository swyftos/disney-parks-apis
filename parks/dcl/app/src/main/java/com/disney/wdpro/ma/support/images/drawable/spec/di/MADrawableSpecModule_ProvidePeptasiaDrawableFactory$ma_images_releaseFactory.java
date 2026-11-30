package com.disney.wdpro.ma.support.images.drawable.spec.di;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAPeptasiaDrawableFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MADrawableSpecModule_ProvidePeptasiaDrawableFactory$ma_images_releaseFactory implements Factory<MADrawableFactory<?>> {
    private final MADrawableSpecModule module;
    private final Provider<MAPeptasiaDrawableFactory> peptasiaDrawableFactoryProvider;

    public MADrawableSpecModule_ProvidePeptasiaDrawableFactory$ma_images_releaseFactory(MADrawableSpecModule mADrawableSpecModule, Provider<MAPeptasiaDrawableFactory> provider) {
        this.module = mADrawableSpecModule;
        this.peptasiaDrawableFactoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public MADrawableFactory<?> get() {
        return providePeptasiaDrawableFactory$ma_images_release(this.module, this.peptasiaDrawableFactoryProvider.get());
    }

    public static MADrawableSpecModule_ProvidePeptasiaDrawableFactory$ma_images_releaseFactory create(MADrawableSpecModule mADrawableSpecModule, Provider<MAPeptasiaDrawableFactory> provider) {
        return new MADrawableSpecModule_ProvidePeptasiaDrawableFactory$ma_images_releaseFactory(mADrawableSpecModule, provider);
    }

    public static MADrawableFactory<?> providePeptasiaDrawableFactory$ma_images_release(MADrawableSpecModule mADrawableSpecModule, MAPeptasiaDrawableFactory mAPeptasiaDrawableFactory) {
        return (MADrawableFactory) Preconditions.checkNotNullFromProvides(mADrawableSpecModule.providePeptasiaDrawableFactory$ma_images_release(mAPeptasiaDrawableFactory));
    }
}
