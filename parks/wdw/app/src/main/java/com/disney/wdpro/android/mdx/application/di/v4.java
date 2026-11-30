package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class v4 implements jm0.e<VirtualQueueRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final k3 module;

    private v4(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = k3Var;
        this.finderDBProvider = jVar;
    }

    public static v4 a(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new v4(k3Var, jVar);
    }

    public static VirtualQueueRepository c(k3 k3Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (VirtualQueueRepository) jm0.i.e(k3Var.O(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VirtualQueueRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
