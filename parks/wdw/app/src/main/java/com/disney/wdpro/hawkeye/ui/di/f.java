package com.disney.wdpro.hawkeye.ui.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import su.ClaimableProduct;

/* JADX INFO: loaded from: classes37.dex */
public final class f implements jm0.e<ModelMapper<ClaimableProduct, ts.a>> {
    private final jm0.j<ss.a> mapperProvider;
    private final d module;

    private f(d dVar, jm0.j<ss.a> jVar) {
        this.module = dVar;
        this.mapperProvider = jVar;
    }

    public static f a(d dVar, jm0.j<ss.a> jVar) {
        return new f(dVar, jVar);
    }

    public static ModelMapper<ClaimableProduct, ts.a> c(d dVar, ss.a aVar) {
        return (ModelMapper) jm0.i.e(dVar.a(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ClaimableProduct, ts.a> get() {
        return c(this.module, (ss.a) this.mapperProvider.get());
    }
}
