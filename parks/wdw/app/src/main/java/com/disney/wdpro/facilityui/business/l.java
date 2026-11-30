package com.disney.wdpro.facilityui.business;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<k> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private l(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static l a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new l(jVar, jVar2, jVar3);
    }

    public static k c(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.commons.utils.l lVar) {
        return new k(context, xVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
