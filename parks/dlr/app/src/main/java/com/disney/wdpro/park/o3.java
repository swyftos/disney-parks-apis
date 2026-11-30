package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class o3 implements tk0.e<ProxyFactory> {
    private final tk0.j<InvocationCallableFactory> invocationCallableFactoryProvider;
    private final n1 module;

    private o3(n1 n1Var, tk0.j<InvocationCallableFactory> jVar) {
        this.module = n1Var;
        this.invocationCallableFactoryProvider = jVar;
    }

    public static o3 a(n1 n1Var, tk0.j<InvocationCallableFactory> jVar) {
        return new o3(n1Var, jVar);
    }

    public static ProxyFactory c(n1 n1Var, InvocationCallableFactory invocationCallableFactory) {
        return (ProxyFactory) tk0.i.e(n1Var.z0(invocationCallableFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProxyFactory get() {
        return c(this.module, (InvocationCallableFactory) this.invocationCallableFactoryProvider.get());
    }
}
