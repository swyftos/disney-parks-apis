package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u0 implements tk0.e<MADetailCouchbaseChannel> {
    private final t0 module;

    private u0(t0 t0Var) {
        this.module = t0Var;
    }

    public static u0 a(t0 t0Var) {
        return new u0(t0Var);
    }

    public static MADetailCouchbaseChannel c(t0 t0Var) {
        return (MADetailCouchbaseChannel) tk0.i.e(t0Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADetailCouchbaseChannel get() {
        return c(this.module);
    }
}
