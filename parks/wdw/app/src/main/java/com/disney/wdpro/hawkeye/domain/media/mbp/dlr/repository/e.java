package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository;

import jm0.j;
import pu.m;

/* JADX INFO: loaded from: classes33.dex */
public final class e implements jm0.e<d> {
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
