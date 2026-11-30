package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<c> {
    private final j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;

    private d(j<com.disney.wdpro.hawkeye.headless.api.c> jVar) {
        this.headlessApiProvider = jVar;
    }

    public static d a(j<com.disney.wdpro.hawkeye.headless.api.c> jVar) {
        return new d(jVar);
    }

    public static c c(com.disney.wdpro.hawkeye.headless.api.c cVar) {
        return new c(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get());
    }
}
