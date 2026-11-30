package com.disney.wdpro.park.analytics;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class k implements dl0.e<j> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private k(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<qm.n> jVar3) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static k a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<qm.n> jVar3) {
        return new k(jVar, jVar2, jVar3);
    }

    public static j c(Context context, com.disney.wdpro.commons.n nVar, qm.n nVar2) {
        return new j(context, nVar, nVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
