package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes22.dex */
public final class n3 implements jm0.e<ProxyFactory> {
    private final jm0.j<InvocationCallableFactory> invocationCallableFactoryProvider;
    private final n1 module;

    private n3(n1 n1Var, jm0.j<InvocationCallableFactory> jVar) {
        this.module = n1Var;
        this.invocationCallableFactoryProvider = jVar;
    }

    public static n3 a(n1 n1Var, jm0.j<InvocationCallableFactory> jVar) {
        return new n3(n1Var, jVar);
    }

    public static ProxyFactory c(n1 n1Var, InvocationCallableFactory invocationCallableFactory) {
        return (ProxyFactory) jm0.i.e(n1Var.y0(invocationCallableFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProxyFactory get() {
        return c(this.module, (InvocationCallableFactory) this.invocationCallableFactoryProvider.get());
    }
}
