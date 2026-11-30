package com.disney.wdpro.ma.support.images.drawable.spec.di;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAColorDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MADrawableSpecModule_ProvideColorDrawableFactory$ma_images_releaseFactory implements e<MADrawableFactory<?>> {
    private final j<MAColorDrawableFactory> colorDrawableFactoryProvider;
    private final MADrawableSpecModule module;

    private MADrawableSpecModule_ProvideColorDrawableFactory$ma_images_releaseFactory(MADrawableSpecModule mADrawableSpecModule, j<MAColorDrawableFactory> jVar) {
        this.module = mADrawableSpecModule;
        this.colorDrawableFactoryProvider = jVar;
    }

    public static MADrawableSpecModule_ProvideColorDrawableFactory$ma_images_releaseFactory create(MADrawableSpecModule mADrawableSpecModule, j<MAColorDrawableFactory> jVar) {
        return new MADrawableSpecModule_ProvideColorDrawableFactory$ma_images_releaseFactory(mADrawableSpecModule, jVar);
    }

    public static MADrawableFactory<?> provideColorDrawableFactory$ma_images_release(MADrawableSpecModule mADrawableSpecModule, MAColorDrawableFactory mAColorDrawableFactory) {
        return (MADrawableFactory) i.e(mADrawableSpecModule.provideColorDrawableFactory$ma_images_release(mAColorDrawableFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADrawableFactory<?> m2get() {
        return provideColorDrawableFactory$ma_images_release(this.module, (MAColorDrawableFactory) this.colorDrawableFactoryProvider.get());
    }
}
