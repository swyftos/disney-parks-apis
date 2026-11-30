package com.disney.wdpro.ma.support.images.drawable.spec.di;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAPeptasiaDrawableFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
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
    public MADrawableFactory<?> m14get() {
        return providePeptasiaDrawableFactory$ma_images_release(this.module, (MAPeptasiaDrawableFactory) this.peptasiaDrawableFactoryProvider.get());
    }
}
