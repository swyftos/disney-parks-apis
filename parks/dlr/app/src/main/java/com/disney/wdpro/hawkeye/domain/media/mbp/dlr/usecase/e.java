package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class e implements tk0.e<d> {
    private final j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b> mbpDetailsRepositoryProvider;

    private e(j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b> jVar) {
        this.mbpDetailsRepositoryProvider = jVar;
    }

    public static e a(j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b> jVar) {
        return new e(jVar);
    }

    public static d c(com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b bVar) {
        return new d(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b) this.mbpDetailsRepositoryProvider.get());
    }
}
