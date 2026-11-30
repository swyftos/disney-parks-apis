package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.android.mdx.models.finder.MapConfigurationProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class b1 implements jm0.e<com.disney.wdpro.commons.k> {
    private final jm0.j<MapConfigurationProvider> mapProvider;
    private final m0 module;

    private b1(m0 m0Var, jm0.j<MapConfigurationProvider> jVar) {
        this.module = m0Var;
        this.mapProvider = jVar;
    }

    public static b1 a(m0 m0Var, jm0.j<MapConfigurationProvider> jVar) {
        return new b1(m0Var, jVar);
    }

    public static com.disney.wdpro.commons.k c(m0 m0Var, MapConfigurationProvider mapConfigurationProvider) {
        return (com.disney.wdpro.commons.k) jm0.i.e(m0Var.s(mapConfigurationProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.k get() {
        return c(this.module, (MapConfigurationProvider) this.mapProvider.get());
    }
}
