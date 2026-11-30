package com.disney.wdpro.ma.support.images.url;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MAImageUrlLoader_Factory implements e<MAImageUrlLoader> {
    private final j<MADrawableFactoryProvider> drawableFactoryProvider;

    private MAImageUrlLoader_Factory(j<MADrawableFactoryProvider> jVar) {
        this.drawableFactoryProvider = jVar;
    }

    public static MAImageUrlLoader_Factory create(j<MADrawableFactoryProvider> jVar) {
        return new MAImageUrlLoader_Factory(jVar);
    }

    public static MAImageUrlLoader newInstance(MADrawableFactoryProvider mADrawableFactoryProvider) {
        return new MAImageUrlLoader(mADrawableFactoryProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageUrlLoader m23get() {
        return newInstance((MADrawableFactoryProvider) this.drawableFactoryProvider.get());
    }
}
