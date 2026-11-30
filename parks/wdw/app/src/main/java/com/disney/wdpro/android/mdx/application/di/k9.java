package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;

/* JADX INFO: loaded from: classes32.dex */
public final class k9 implements jm0.e<MADetailCouchbaseChannel> {
    private final j9 module;

    private k9(j9 j9Var) {
        this.module = j9Var;
    }

    public static k9 a(j9 j9Var) {
        return new k9(j9Var);
    }

    public static MADetailCouchbaseChannel c(j9 j9Var) {
        return (MADetailCouchbaseChannel) jm0.i.e(j9Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADetailCouchbaseChannel get() {
        return c(this.module);
    }
}
