package com.disney.wdpro.android.mdx.application.di;

import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: classes32.dex */
public final class p3 implements jm0.e<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> {
    private final jm0.j<Set<com.disney.wdpro.dash.couchbase.n>> collectionChangeListenersProvider;
    private final k3 module;

    private p3(k3 k3Var, jm0.j<Set<com.disney.wdpro.dash.couchbase.n>> jVar) {
        this.module = k3Var;
        this.collectionChangeListenersProvider = jVar;
    }

    public static p3 a(k3 k3Var, jm0.j<Set<com.disney.wdpro.dash.couchbase.n>> jVar) {
        return new p3(k3Var, jVar);
    }

    public static Optional<Set<com.disney.wdpro.dash.couchbase.n>> c(k3 k3Var, Set<com.disney.wdpro.dash.couchbase.n> set) {
        return (Optional) jm0.i.e(k3Var.i(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Optional<Set<com.disney.wdpro.dash.couchbase.n>> get() {
        return c(this.module, (Set) this.collectionChangeListenersProvider.get());
    }
}
