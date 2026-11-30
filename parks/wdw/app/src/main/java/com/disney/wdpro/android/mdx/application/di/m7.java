package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class m7 implements jm0.e<com.disney.wdpro.android.mdx.dashboard.commands.a> {
    private final i7 module;
    private final jm0.j<com.disney.wdpro.android.mdx.dashboard.commands.d> myPlansIDCImplManagerImplProvider;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private m7(i7 i7Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.dashboard.commands.d> jVar2) {
        this.module = i7Var;
        this.proxyFactoryProvider = jVar;
        this.myPlansIDCImplManagerImplProvider = jVar2;
    }

    public static m7 a(i7 i7Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.dashboard.commands.d> jVar2) {
        return new m7(i7Var, jVar, jVar2);
    }

    public static com.disney.wdpro.android.mdx.dashboard.commands.a c(i7 i7Var, ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.dashboard.commands.d dVar) {
        return (com.disney.wdpro.android.mdx.dashboard.commands.a) jm0.i.e(i7Var.d(proxyFactory, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.android.mdx.dashboard.commands.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.android.mdx.dashboard.commands.d) this.myPlansIDCImplManagerImplProvider.get());
    }
}
