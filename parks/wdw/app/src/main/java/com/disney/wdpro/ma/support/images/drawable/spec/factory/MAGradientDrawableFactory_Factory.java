package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes18.dex */
public final class MAGradientDrawableFactory_Factory implements e<MAGradientDrawableFactory> {
    private final j<Context> contextProvider;

    private MAGradientDrawableFactory_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static MAGradientDrawableFactory_Factory create(j<Context> jVar) {
        return new MAGradientDrawableFactory_Factory(jVar);
    }

    public static MAGradientDrawableFactory newInstance(Context context) {
        return new MAGradientDrawableFactory(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGradientDrawableFactory m6get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
