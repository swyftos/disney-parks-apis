package com.disney.wdpro.park.analytics;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class t implements dl0.e<s> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qm.n> crashHelperProvider;

    private t(dl0.j<Context> jVar, dl0.j<qm.j> jVar2, dl0.j<qm.n> jVar3) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static t a(dl0.j<Context> jVar, dl0.j<qm.j> jVar2, dl0.j<qm.n> jVar3) {
        return new t(jVar, jVar2, jVar3);
    }

    public static s c(Context context, qm.j jVar, qm.n nVar) {
        return new s(context, jVar, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((Context) this.contextProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
