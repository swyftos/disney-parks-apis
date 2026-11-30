package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commons.config.CacheTTlConfigUtil;
import com.disney.wdpro.midichlorian.InvocationCache;

/* JADX INFO: loaded from: classes32.dex */
public final class u9 implements jm0.e<InvocationCache> {
    private final jm0.j<CacheTTlConfigUtil> cacheTTlConfigUtilProvider;
    private final t9 module;

    private u9(t9 t9Var, jm0.j<CacheTTlConfigUtil> jVar) {
        this.module = t9Var;
        this.cacheTTlConfigUtilProvider = jVar;
    }

    public static u9 a(t9 t9Var, jm0.j<CacheTTlConfigUtil> jVar) {
        return new u9(t9Var, jVar);
    }

    public static InvocationCache c(t9 t9Var, CacheTTlConfigUtil cacheTTlConfigUtil) {
        return (InvocationCache) jm0.i.e(t9Var.a(cacheTTlConfigUtil));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InvocationCache get() {
        return c(this.module, (CacheTTlConfigUtil) this.cacheTTlConfigUtilProvider.get());
    }
}
