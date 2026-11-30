package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commons.config.CacheTTlConfigUtil;
import com.disney.wdpro.midichlorian.InvocationCache;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class q3 implements tk0.e<InvocationCache> {
    private final tk0.j<CacheTTlConfigUtil> cacheTTlConfigUtilProvider;
    private final p3 module;

    private q3(p3 p3Var, tk0.j<CacheTTlConfigUtil> jVar) {
        this.module = p3Var;
        this.cacheTTlConfigUtilProvider = jVar;
    }

    public static q3 a(p3 p3Var, tk0.j<CacheTTlConfigUtil> jVar) {
        return new q3(p3Var, jVar);
    }

    public static InvocationCache c(p3 p3Var, CacheTTlConfigUtil cacheTTlConfigUtil) {
        return (InvocationCache) tk0.i.e(p3Var.a(cacheTTlConfigUtil));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InvocationCache get() {
        return c(this.module, (CacheTTlConfigUtil) this.cacheTTlConfigUtilProvider.get());
    }
}
