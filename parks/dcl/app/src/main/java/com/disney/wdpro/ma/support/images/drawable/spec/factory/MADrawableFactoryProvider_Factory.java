package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import com.disney.wdpro.analytics.CrashHelper;
import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MADrawableFactoryProvider_Factory implements Factory<MADrawableFactoryProvider> {
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Map<Class<?>, MADrawableFactory<?>>> mapProvider;

    public MADrawableFactoryProvider_Factory(Provider<CrashHelper> provider, Provider<Map<Class<?>, MADrawableFactory<?>>> provider2) {
        this.crashHelperProvider = provider;
        this.mapProvider = provider2;
    }

    @Override // javax.inject.Provider
    public MADrawableFactoryProvider get() {
        return newInstance(this.crashHelperProvider.get(), this.mapProvider.get());
    }

    public static MADrawableFactoryProvider_Factory create(Provider<CrashHelper> provider, Provider<Map<Class<?>, MADrawableFactory<?>>> provider2) {
        return new MADrawableFactoryProvider_Factory(provider, provider2);
    }

    public static MADrawableFactoryProvider newInstance(CrashHelper crashHelper, Map<Class<?>, MADrawableFactory<?>> map) {
        return new MADrawableFactoryProvider(crashHelper, map);
    }
}
