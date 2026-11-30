package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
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
    public MAGradientDrawableFactory m17get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
