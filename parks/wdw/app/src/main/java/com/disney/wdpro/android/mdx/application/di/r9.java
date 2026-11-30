package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class r9 implements jm0.e<com.disney.wdpro.android.mdx.business.my_plan.e> {
    private final o9 module;
    private final jm0.j<com.disney.wdpro.android.mdx.business.my_plan.g> myPlansManagerProvider;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private r9(o9 o9Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.my_plan.g> jVar2) {
        this.module = o9Var;
        this.proxyFactoryProvider = jVar;
        this.myPlansManagerProvider = jVar2;
    }

    public static r9 a(o9 o9Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.my_plan.g> jVar2) {
        return new r9(o9Var, jVar, jVar2);
    }

    public static com.disney.wdpro.android.mdx.business.my_plan.e c(o9 o9Var, ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.my_plan.g gVar) {
        return (com.disney.wdpro.android.mdx.business.my_plan.e) jm0.i.e(o9Var.c(proxyFactory, gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.android.mdx.business.my_plan.e get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.android.mdx.business.my_plan.g) this.myPlansManagerProvider.get());
    }
}
