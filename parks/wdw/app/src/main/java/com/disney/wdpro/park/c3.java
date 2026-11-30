package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes22.dex */
public final class c3 implements jm0.e<InvocationCallableFactory> {
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<InvocationCache> invocationCacheProvider;
    private final n1 module;

    private c3(n1 n1Var, jm0.j<StickyEventBus> jVar, jm0.j<InvocationCache> jVar2) {
        this.module = n1Var;
        this.busProvider = jVar;
        this.invocationCacheProvider = jVar2;
    }

    public static c3 a(n1 n1Var, jm0.j<StickyEventBus> jVar, jm0.j<InvocationCache> jVar2) {
        return new c3(n1Var, jVar, jVar2);
    }

    public static InvocationCallableFactory c(n1 n1Var, StickyEventBus stickyEventBus, InvocationCache invocationCache) {
        return (InvocationCallableFactory) jm0.i.e(n1Var.n0(stickyEventBus, invocationCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InvocationCallableFactory get() {
        return c(this.module, (StickyEventBus) this.busProvider.get(), (InvocationCache) this.invocationCacheProvider.get());
    }
}
