package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository;

import cu.m;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class e implements tk0.e<d> {
    private final j<m> productsResourceProvider;

    private e(j<m> jVar) {
        this.productsResourceProvider = jVar;
    }

    public static e a(j<m> jVar) {
        return new e(jVar);
    }

    public static d c(m mVar) {
        return new d(mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((m) this.productsResourceProvider.get());
    }
}
