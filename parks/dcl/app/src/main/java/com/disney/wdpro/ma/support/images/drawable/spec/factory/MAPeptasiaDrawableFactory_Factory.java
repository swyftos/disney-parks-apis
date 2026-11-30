package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MAPeptasiaDrawableFactory_Factory implements Factory<MAPeptasiaDrawableFactory> {
    private final Provider<Context> contextProvider;

    public MAPeptasiaDrawableFactory_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public MAPeptasiaDrawableFactory get() {
        return newInstance(this.contextProvider.get());
    }

    public static MAPeptasiaDrawableFactory_Factory create(Provider<Context> provider) {
        return new MAPeptasiaDrawableFactory_Factory(provider);
    }

    public static MAPeptasiaDrawableFactory newInstance(Context context) {
        return new MAPeptasiaDrawableFactory(context);
    }
}
