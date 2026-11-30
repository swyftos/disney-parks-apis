package com.disney.wdpro.park;

import com.disney.wdpro.ma.das.api.DasApi;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class u implements tk0.e<t> {
    private final tk0.j<DasApi> dasApiProvider;

    private u(tk0.j<DasApi> jVar) {
        this.dasApiProvider = jVar;
    }

    public static u a(tk0.j<DasApi> jVar) {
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
