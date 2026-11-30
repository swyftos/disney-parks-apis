package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 implements jm0.e<k1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private l1(jm0.j<com.disney.wdpro.commons.utils.l> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<Context> jVar4) {
        this.glueTextUtilProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static l1 a(jm0.j<com.disney.wdpro.commons.utils.l> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<Context> jVar4) {
        return new l1(jVar, jVar2, jVar3, jVar4);
    }

    public static k1 c(com.disney.wdpro.commons.utils.l lVar) {
        return new k1(lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k1 get() {
        k1 k1VarC = c((com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        m1.c(k1VarC, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        m1.a(k1VarC, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        m1.b(k1VarC, (Context) this.contextProvider.get());
        return k1VarC;
    }
}
