package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MAPeptasiaDrawableFactory_Factory implements Factory<MAPeptasiaDrawableFactory> {
    private final Provider<Context> contextProvider;

    public MAPeptasiaDrawableFactory_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPeptasiaDrawableFactory m9779get() {
        return newInstance((Context) this.contextProvider.get());
    }

    public static MAPeptasiaDrawableFactory_Factory create(Provider<Context> provider) {
        return new MAPeptasiaDrawableFactory_Factory(provider);
    }

    public static MAPeptasiaDrawableFactory newInstance(Context context) {
        return new MAPeptasiaDrawableFactory(context);
    }
}
