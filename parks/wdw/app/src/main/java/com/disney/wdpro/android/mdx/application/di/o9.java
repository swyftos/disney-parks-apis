package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class o9 {
    @Singleton
    com.disney.wdpro.android.mdx.business.b a(ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.c cVar) {
        return (com.disney.wdpro.android.mdx.business.b) proxyFactory.createProxy(cVar);
    }

    @Singleton
    com.disney.wdpro.android.mdx.business.e b(ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.f fVar) {
        return (com.disney.wdpro.android.mdx.business.e) proxyFactory.createProxy(fVar);
    }

    @Singleton
    com.disney.wdpro.android.mdx.business.my_plan.e c(ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.my_plan.g gVar) {
        return (com.disney.wdpro.android.mdx.business.my_plan.e) proxyFactory.createProxy(gVar);
    }

    @Singleton
    com.disney.wdpro.android.mdx.business.j d(ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.k kVar) {
        return (com.disney.wdpro.android.mdx.business.j) proxyFactory.createProxy(kVar);
    }
}
