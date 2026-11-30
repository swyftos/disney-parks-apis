package com.disney.wdpro.ma.support.images.drawable.spec.di;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAPeptasiaDrawableFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MADrawableSpecModule_ProvidePeptasiaDrawableFactory$ma_images_releaseFactory implements e<MADrawableFactory<?>> {
    private final MADrawableSpecModule module;
    private final j<MAPeptasiaDrawableFactory> peptasiaDrawableFactoryProvider;

    private MADrawableSpecModule_ProvidePeptasiaDrawableFactory$ma_images_releaseFactory(MADrawableSpecModule mADrawableSpecModule, j<MAPeptasiaDrawableFactory> jVar) {
        this.module = mADrawableSpecModule;
        this.peptasiaDrawableFactoryProvider = jVar;
    }

    public static MADrawableSpecModule_ProvidePeptasiaDrawableFactory$ma_images_releaseFactory create(MADrawableSpecModule mADrawableSpecModule, j<MAPeptasiaDrawableFactory> jVar) {
        return new MADrawableSpecModule_ProvidePeptasiaDrawableFactory$ma_images_releaseFactory(mADrawableSpecModule, jVar);
    }

    public static MADrawableFactory<?> providePeptasiaDrawableFactory$ma_images_release(MADrawableSpecModule mADrawableSpecModule, MAPeptasiaDrawableFactory mAPeptasiaDrawableFactory) {
        return (MADrawableFactory) i.e(mADrawableSpecModule.providePeptasiaDrawableFactory$ma_images_release(mAPeptasiaDrawableFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADrawableFactory<?> m3get() {
        return providePeptasiaDrawableFactory$ma_images_release(this.module, (MAPeptasiaDrawableFactory) this.peptasiaDrawableFactoryProvider.get());
    }
}
