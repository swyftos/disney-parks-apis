package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MAPeptasiaDrawableFactory_Factory implements e<MAPeptasiaDrawableFactory> {
    private final j<Context> contextProvider;

    private MAPeptasiaDrawableFactory_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static MAPeptasiaDrawableFactory_Factory create(j<Context> jVar) {
        return new MAPeptasiaDrawableFactory_Factory(jVar);
    }

    public static MAPeptasiaDrawableFactory newInstance(Context context) {
        return new MAPeptasiaDrawableFactory(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPeptasiaDrawableFactory m7get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
