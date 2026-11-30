package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;

/* JADX INFO: loaded from: classes32.dex */
public final class pc implements jm0.e<OrionCouchbaseChannel> {
    private final nc module;

    private pc(nc ncVar) {
        this.module = ncVar;
    }

    public static pc a(nc ncVar) {
        return new pc(ncVar);
    }

    public static OrionCouchbaseChannel c(nc ncVar) {
        return (OrionCouchbaseChannel) jm0.i.e(ncVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionCouchbaseChannel get() {
        return c(this.module);
    }
}
