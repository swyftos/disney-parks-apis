package com.disney.wdpro.ma.support.images.drawable.spec.di;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MADrawableSpecModule_ProvideBackgroundDrawableSpec$ma_images_releaseFactory implements Factory<MADrawableFactory<?>> {
    private final Provider<MAGradientDrawableFactory> backgroundDrawableFactoryProvider;
    private final MADrawableSpecModule module;

    public MADrawableSpecModule_ProvideBackgroundDrawableSpec$ma_images_releaseFactory(MADrawableSpecModule mADrawableSpecModule, Provider<MAGradientDrawableFactory> provider) {
        this.module = mADrawableSpecModule;
        this.backgroundDrawableFactoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public MADrawableFactory<?> get() {
        return provideBackgroundDrawableSpec$ma_images_release(this.module, this.backgroundDrawableFactoryProvider.get());
    }

    public static MADrawableSpecModule_ProvideBackgroundDrawableSpec$ma_images_releaseFactory create(MADrawableSpecModule mADrawableSpecModule, Provider<MAGradientDrawableFactory> provider) {
        return new MADrawableSpecModule_ProvideBackgroundDrawableSpec$ma_images_releaseFactory(mADrawableSpecModule, provider);
    }

    public static MADrawableFactory<?> provideBackgroundDrawableSpec$ma_images_release(MADrawableSpecModule mADrawableSpecModule, MAGradientDrawableFactory mAGradientDrawableFactory) {
        return (MADrawableFactory) Preconditions.checkNotNullFromProvides(mADrawableSpecModule.provideBackgroundDrawableSpec$ma_images_release(mAGradientDrawableFactory));
    }
}
