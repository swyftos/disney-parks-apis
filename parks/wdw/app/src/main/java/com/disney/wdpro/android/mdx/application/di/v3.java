package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueLifeCycle;

/* JADX INFO: loaded from: classes32.dex */
public final class v3 implements jm0.e<com.disney.wdpro.park.finder.b> {
    private final jm0.j<Context> contextProvider;
    private final k3 module;
    private final jm0.j<VirtualQueueLifeCycle> virtualQueueLifeCycleProvider;

    private v3(k3 k3Var, jm0.j<Context> jVar, jm0.j<VirtualQueueLifeCycle> jVar2) {
        this.module = k3Var;
        this.contextProvider = jVar;
        this.virtualQueueLifeCycleProvider = jVar2;
    }

    public static v3 a(k3 k3Var, jm0.j<Context> jVar, jm0.j<VirtualQueueLifeCycle> jVar2) {
        return new v3(k3Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.finder.b c(k3 k3Var, Context context, VirtualQueueLifeCycle virtualQueueLifeCycle) {
        return (com.disney.wdpro.park.finder.b) jm0.i.e(k3Var.o(context, virtualQueueLifeCycle));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.finder.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (VirtualQueueLifeCycle) this.virtualQueueLifeCycleProvider.get());
    }
}
