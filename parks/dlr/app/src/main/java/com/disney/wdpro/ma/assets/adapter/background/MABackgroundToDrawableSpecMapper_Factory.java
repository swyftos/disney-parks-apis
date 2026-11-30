package com.disney.wdpro.ma.assets.adapter.background;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class MABackgroundToDrawableSpecMapper_Factory implements e<MABackgroundToDrawableSpecMapper> {
    private final j<Context> contextProvider;

    private MABackgroundToDrawableSpecMapper_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static MABackgroundToDrawableSpecMapper_Factory create(j<Context> jVar) {
        return new MABackgroundToDrawableSpecMapper_Factory(jVar);
    }

    public static MABackgroundToDrawableSpecMapper newInstance(Context context) {
        return new MABackgroundToDrawableSpecMapper(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MABackgroundToDrawableSpecMapper m1get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
