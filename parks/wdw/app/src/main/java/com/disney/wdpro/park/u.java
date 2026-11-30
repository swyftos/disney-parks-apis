package com.disney.wdpro.park;

import com.disney.wdpro.ma.das.api.DasApi;

/* JADX INFO: loaded from: classes22.dex */
public final class u implements jm0.e<t> {
    private final jm0.j<DasApi> dasApiProvider;

    private u(jm0.j<DasApi> jVar) {
        this.dasApiProvider = jVar;
    }

    public static u a(jm0.j<DasApi> jVar) {
        return new u(jVar);
    }

    public static t c(DasApi dasApi) {
        return new t(dasApi);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((DasApi) this.dasApiProvider.get());
    }
}
