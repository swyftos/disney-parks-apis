package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class d3 implements tk0.e<InvocationCallableFactory> {
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<InvocationCache> invocationCacheProvider;
    private final n1 module;

    private d3(n1 n1Var, tk0.j<StickyEventBus> jVar, tk0.j<InvocationCache> jVar2) {
        this.module = n1Var;
        this.busProvider = jVar;
        this.invocationCacheProvider = jVar2;
    }

    public static d3 a(n1 n1Var, tk0.j<StickyEventBus> jVar, tk0.j<InvocationCache> jVar2) {
        return new d3(n1Var, jVar, jVar2);
    }

    public static InvocationCallableFactory c(n1 n1Var, StickyEventBus stickyEventBus, InvocationCache invocationCache) {
        return (InvocationCallableFactory) tk0.i.e(n1Var.o0(stickyEventBus, invocationCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InvocationCallableFactory get() {
        return c(this.module, (StickyEventBus) this.busProvider.get(), (InvocationCache) this.invocationCacheProvider.get());
    }
}
