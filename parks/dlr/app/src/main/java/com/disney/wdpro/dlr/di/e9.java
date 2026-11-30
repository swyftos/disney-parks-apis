package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e9 implements tk0.e<OrionCouchbaseChannel> {
    private final c9 module;

    private e9(c9 c9Var) {
        this.module = c9Var;
    }

    public static e9 a(c9 c9Var) {
        return new e9(c9Var);
    }

    public static OrionCouchbaseChannel c(c9 c9Var) {
        return (OrionCouchbaseChannel) tk0.i.e(c9Var.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionCouchbaseChannel get() {
        return c(this.module);
    }
}
