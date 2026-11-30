package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.session_sync.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class j1 implements e<k> {
    private final j<c1.b> holderProvider;
    private final c1 module;

    private j1(c1 c1Var, j<c1.b> jVar) {
        this.module = c1Var;
        this.holderProvider = jVar;
    }

    public static j1 a(c1 c1Var, j<c1.b> jVar) {
        return new j1(c1Var, jVar);
    }

    public static k c(c1 c1Var, c1.b bVar) {
        return (k) i.e(c1Var.d(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c(this.module, (c1.b) this.holderProvider.get());
    }
}
