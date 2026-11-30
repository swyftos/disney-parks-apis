package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class q9 implements jm0.e<com.disney.wdpro.android.mdx.business.e> {
    private final jm0.j<com.disney.wdpro.android.mdx.business.f> friendManagerProvider;
    private final o9 module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private q9(o9 o9Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.f> jVar2) {
        this.module = o9Var;
        this.proxyFactoryProvider = jVar;
        this.friendManagerProvider = jVar2;
    }

    public static q9 a(o9 o9Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.f> jVar2) {
        return new q9(o9Var, jVar, jVar2);
    }

    public static com.disney.wdpro.android.mdx.business.e c(o9 o9Var, ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.f fVar) {
        return (com.disney.wdpro.android.mdx.business.e) jm0.i.e(o9Var.b(proxyFactory, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.android.mdx.business.e get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.android.mdx.business.f) this.friendManagerProvider.get());
    }
}
