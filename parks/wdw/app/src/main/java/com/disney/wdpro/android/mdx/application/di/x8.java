package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.mmdp.data.common.couchbase.MmdpCouchbaseChannel;

/* JADX INFO: loaded from: classes32.dex */
public final class x8 implements jm0.e<MmdpCouchbaseChannel> {
    private final w8 module;

    private x8(w8 w8Var) {
        this.module = w8Var;
    }

    public static x8 a(w8 w8Var) {
        return new x8(w8Var);
    }

    public static MmdpCouchbaseChannel c(w8 w8Var) {
        return (MmdpCouchbaseChannel) jm0.i.e(w8Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MmdpCouchbaseChannel get() {
        return c(this.module);
    }
}
