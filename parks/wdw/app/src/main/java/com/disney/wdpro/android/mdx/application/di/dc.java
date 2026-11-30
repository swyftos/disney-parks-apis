package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.opp.dine.data.services.order.arrival.ArrivalWindowEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class dc implements jm0.e<ArrivalWindowEnvironment> {
    private final cc module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private dc(cc ccVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = ccVar;
        this.wdwEnvironmentProvider = jVar;
    }

    public static dc a(cc ccVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new dc(ccVar, jVar);
    }

    public static ArrivalWindowEnvironment c(cc ccVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (ArrivalWindowEnvironment) jm0.i.e(ccVar.e(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
