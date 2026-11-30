package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MAGradientDrawableFactory_Factory implements Factory<MAGradientDrawableFactory> {
    private final Provider<Context> contextProvider;

    public MAGradientDrawableFactory_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public MAGradientDrawableFactory get() {
        return newInstance(this.contextProvider.get());
    }

    public static MAGradientDrawableFactory_Factory create(Provider<Context> provider) {
        return new MAGradientDrawableFactory_Factory(provider);
    }

    public static MAGradientDrawableFactory newInstance(Context context) {
        return new MAGradientDrawableFactory(context);
    }
}
