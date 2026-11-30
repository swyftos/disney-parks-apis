package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import com.disney.wdpro.analytics.o;
import java.util.Map;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MADrawableFactoryProvider_Factory implements e<MADrawableFactoryProvider> {
    private final j<o> crashHelperProvider;
    private final j<Map<Class<?>, MADrawableFactory<?>>> mapProvider;

    private MADrawableFactoryProvider_Factory(j<o> jVar, j<Map<Class<?>, MADrawableFactory<?>>> jVar2) {
        this.crashHelperProvider = jVar;
        this.mapProvider = jVar2;
    }

    public static MADrawableFactoryProvider_Factory create(j<o> jVar, j<Map<Class<?>, MADrawableFactory<?>>> jVar2) {
        return new MADrawableFactoryProvider_Factory(jVar, jVar2);
    }

    public static MADrawableFactoryProvider newInstance(o oVar, Map<Class<?>, MADrawableFactory<?>> map) {
        return new MADrawableFactoryProvider(oVar, map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADrawableFactoryProvider m5get() {
        return newInstance((o) this.crashHelperProvider.get(), (Map) this.mapProvider.get());
    }
}
