package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class p9 implements jm0.e<com.disney.wdpro.android.mdx.business.b> {
    private final jm0.j<com.disney.wdpro.android.mdx.business.c> avatarManagerProvider;
    private final o9 module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private p9(o9 o9Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.c> jVar2) {
        this.module = o9Var;
        this.proxyFactoryProvider = jVar;
        this.avatarManagerProvider = jVar2;
    }

    public static p9 a(o9 o9Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.c> jVar2) {
        return new p9(o9Var, jVar, jVar2);
    }

    public static com.disney.wdpro.android.mdx.business.b c(o9 o9Var, ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.c cVar) {
        return (com.disney.wdpro.android.mdx.business.b) jm0.i.e(o9Var.a(proxyFactory, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.android.mdx.business.b get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.android.mdx.business.c) this.avatarManagerProvider.get());
    }
}
