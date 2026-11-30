package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MADrawableSpecButtonDelegateAdapter_Factory implements e<MADrawableSpecButtonDelegateAdapter> {
    private final j<MADrawableFactoryProvider> drawableFactoryProvider;

    private MADrawableSpecButtonDelegateAdapter_Factory(j<MADrawableFactoryProvider> jVar) {
        this.drawableFactoryProvider = jVar;
    }

    public static MADrawableSpecButtonDelegateAdapter_Factory create(j<MADrawableFactoryProvider> jVar) {
        return new MADrawableSpecButtonDelegateAdapter_Factory(jVar);
    }

    public static MADrawableSpecButtonDelegateAdapter newInstance(MADrawableFactoryProvider mADrawableFactoryProvider) {
        return new MADrawableSpecButtonDelegateAdapter(mADrawableFactoryProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADrawableSpecButtonDelegateAdapter m3get() {
        return newInstance((MADrawableFactoryProvider) this.drawableFactoryProvider.get());
    }
}
