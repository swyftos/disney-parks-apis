package com.disney.wdpro.dlr.di;

import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class g2 implements tk0.e<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> {
    private final tk0.j<Set<com.disney.wdpro.dash.couchbase.n>> collectionChangeListenersProvider;
    private final a1 module;

    private g2(a1 a1Var, tk0.j<Set<com.disney.wdpro.dash.couchbase.n>> jVar) {
        this.module = a1Var;
        this.collectionChangeListenersProvider = jVar;
    }

    public static g2 a(a1 a1Var, tk0.j<Set<com.disney.wdpro.dash.couchbase.n>> jVar) {
        return new g2(a1Var, jVar);
    }

    public static Optional<Set<com.disney.wdpro.dash.couchbase.n>> c(a1 a1Var, Set<com.disney.wdpro.dash.couchbase.n> set) {
        return (Optional) tk0.i.e(a1Var.H(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Optional<Set<com.disney.wdpro.dash.couchbase.n>> get() {
        return c(this.module, (Set) this.collectionChangeListenersProvider.get());
    }
}
