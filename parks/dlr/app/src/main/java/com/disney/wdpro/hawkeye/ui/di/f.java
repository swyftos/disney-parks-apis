package com.disney.wdpro.hawkeye.ui.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class f implements tk0.e<ModelMapper<fu.d, fs.a>> {
    private final tk0.j<es.a> mapperProvider;
    private final d module;

    private f(d dVar, tk0.j<es.a> jVar) {
        this.module = dVar;
        this.mapperProvider = jVar;
    }

    public static f a(d dVar, tk0.j<es.a> jVar) {
        return new f(dVar, jVar);
    }

    public static ModelMapper<fu.d, fs.a> c(d dVar, es.a aVar) {
        return (ModelMapper) tk0.i.e(dVar.a(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<fu.d, fs.a> get() {
        return c(this.module, (es.a) this.mapperProvider.get());
    }
}
