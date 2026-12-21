package com.disney.wdpro.ma.support.images.drawable.spec.di;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAColorDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MADrawableSpecModule_ProvideColorDrawableFactory$ma_images_releaseFactory implements Factory<MADrawableFactory<?>> {
    private final Provider<MAColorDrawableFactory> colorDrawableFactoryProvider;
    private final MADrawableSpecModule module;

    public MADrawableSpecModule_ProvideColorDrawableFactory$ma_images_releaseFactory(MADrawableSpecModule mADrawableSpecModule, Provider<MAColorDrawableFactory> provider) {
        this.module = mADrawableSpecModule;
        this.colorDrawableFactoryProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADrawableFactory<?> m9773get() {
        return provideColorDrawableFactory$ma_images_release(this.module, (MAColorDrawableFactory) this.colorDrawableFactoryProvider.get());
    }

    public static MADrawableSpecModule_ProvideColorDrawableFactory$ma_images_releaseFactory create(MADrawableSpecModule mADrawableSpecModule, Provider<MAColorDrawableFactory> provider) {
        return new MADrawableSpecModule_ProvideColorDrawableFactory$ma_images_releaseFactory(mADrawableSpecModule, provider);
    }

    public static MADrawableFactory<?> provideColorDrawableFactory$ma_images_release(MADrawableSpecModule mADrawableSpecModule, MAColorDrawableFactory mAColorDrawableFactory) {
        return (MADrawableFactory) Preconditions.checkNotNullFromProvides(mADrawableSpecModule.provideColorDrawableFactory$ma_images_release(mAColorDrawableFactory));
    }
}
