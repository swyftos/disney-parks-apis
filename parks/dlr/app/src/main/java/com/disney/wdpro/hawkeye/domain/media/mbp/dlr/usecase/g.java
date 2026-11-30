package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class g implements tk0.e<f> {
    private final j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c> unlinkRepositoryProvider;

    private g(j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c> jVar) {
        this.unlinkRepositoryProvider = jVar;
    }

    public static g a(j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c> jVar) {
        return new g(jVar);
    }

    public static f c(com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c cVar) {
        return new f(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c) this.unlinkRepositoryProvider.get());
    }
}
