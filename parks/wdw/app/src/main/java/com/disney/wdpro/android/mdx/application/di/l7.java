package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class l7 implements jm0.e<com.disney.wdpro.android.mdx.business.my_plan.a> {
    private final jm0.j<com.disney.wdpro.android.mdx.business.my_plan.b> apiClientProvider;
    private final i7 module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private l7(i7 i7Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.my_plan.b> jVar2) {
        this.module = i7Var;
        this.proxyFactoryProvider = jVar;
        this.apiClientProvider = jVar2;
    }

    public static l7 a(i7 i7Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.android.mdx.business.my_plan.b> jVar2) {
        return new l7(i7Var, jVar, jVar2);
    }

    public static com.disney.wdpro.android.mdx.business.my_plan.a c(i7 i7Var, ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.my_plan.b bVar) {
        return (com.disney.wdpro.android.mdx.business.my_plan.a) jm0.i.e(i7Var.c(proxyFactory, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.android.mdx.business.my_plan.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.android.mdx.business.my_plan.b) this.apiClientProvider.get());
    }
}
