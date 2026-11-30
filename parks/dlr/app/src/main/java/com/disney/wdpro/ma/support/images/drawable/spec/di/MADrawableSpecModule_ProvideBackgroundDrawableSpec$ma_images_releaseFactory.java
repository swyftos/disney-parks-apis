package com.disney.wdpro.ma.support.images.drawable.spec.di;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MADrawableSpecModule_ProvideBackgroundDrawableSpec$ma_images_releaseFactory implements e<MADrawableFactory<?>> {
    private final j<MAGradientDrawableFactory> backgroundDrawableFactoryProvider;
    private final MADrawableSpecModule module;

    private MADrawableSpecModule_ProvideBackgroundDrawableSpec$ma_images_releaseFactory(MADrawableSpecModule mADrawableSpecModule, j<MAGradientDrawableFactory> jVar) {
        this.module = mADrawableSpecModule;
        this.backgroundDrawableFactoryProvider = jVar;
    }

    public static MADrawableSpecModule_ProvideBackgroundDrawableSpec$ma_images_releaseFactory create(MADrawableSpecModule mADrawableSpecModule, j<MAGradientDrawableFactory> jVar) {
        return new MADrawableSpecModule_ProvideBackgroundDrawableSpec$ma_images_releaseFactory(mADrawableSpecModule, jVar);
    }

    public static MADrawableFactory<?> provideBackgroundDrawableSpec$ma_images_release(MADrawableSpecModule mADrawableSpecModule, MAGradientDrawableFactory mAGradientDrawableFactory) {
        return (MADrawableFactory) i.e(mADrawableSpecModule.provideBackgroundDrawableSpec$ma_images_release(mAGradientDrawableFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADrawableFactory<?> m1get() {
        return provideBackgroundDrawableSpec$ma_images_release(this.module, (MAGradientDrawableFactory) this.backgroundDrawableFactoryProvider.get());
    }
}
