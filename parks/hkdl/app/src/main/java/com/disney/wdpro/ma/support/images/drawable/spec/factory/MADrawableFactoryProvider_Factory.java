package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import dl0.e;
import dl0.j;
import java.util.Map;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MADrawableFactoryProvider_Factory implements e<MADrawableFactoryProvider> {
    private final j<n> crashHelperProvider;
    private final j<Map<Class<?>, MADrawableFactory<?>>> mapProvider;

    private MADrawableFactoryProvider_Factory(j<n> jVar, j<Map<Class<?>, MADrawableFactory<?>>> jVar2) {
        this.crashHelperProvider = jVar;
        this.mapProvider = jVar2;
    }

    public static MADrawableFactoryProvider_Factory create(j<n> jVar, j<Map<Class<?>, MADrawableFactory<?>>> jVar2) {
        return new MADrawableFactoryProvider_Factory(jVar, jVar2);
    }

    public static MADrawableFactoryProvider newInstance(n nVar, Map<Class<?>, MADrawableFactory<?>> map) {
        return new MADrawableFactoryProvider(nVar, map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADrawableFactoryProvider m16get() {
        return newInstance((n) this.crashHelperProvider.get(), (Map) this.mapProvider.get());
    }
}
