package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MAGradientDrawableFactory_Factory implements Factory<MAGradientDrawableFactory> {
    private final Provider<Context> contextProvider;

    public MAGradientDrawableFactory_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGradientDrawableFactory m9778get() {
        return newInstance((Context) this.contextProvider.get());
    }

    public static MAGradientDrawableFactory_Factory create(Provider<Context> provider) {
        return new MAGradientDrawableFactory_Factory(provider);
    }

    public static MAGradientDrawableFactory newInstance(Context context) {
        return new MAGradientDrawableFactory(context);
    }
}
