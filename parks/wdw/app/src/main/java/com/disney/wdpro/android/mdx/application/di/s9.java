package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class s9 implements jm0.e<com.disney.wdpro.android.mdx.business.j> {
    private final jm0.j<com.disney.wdpro.android.mdx.business.k> managerProvider;
    private final o9 module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private s9(o9 o9Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.k> jVar2) {
        this.module = o9Var;
        this.proxyFactoryProvider = jVar;
        this.managerProvider = jVar2;
    }

    public static s9 a(o9 o9Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.k> jVar2) {
        return new s9(o9Var, jVar, jVar2);
    }

    public static com.disney.wdpro.android.mdx.business.j c(o9 o9Var, ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.k kVar) {
        return (com.disney.wdpro.android.mdx.business.j) jm0.i.e(o9Var.d(proxyFactory, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.android.mdx.business.j get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.android.mdx.business.k) this.managerProvider.get());
    }
}
