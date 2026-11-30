package com.disney.wdpro.facilityui.business;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements jm0.e<g0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private h0(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static h0 a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new h0(jVar, jVar2);
    }

    public static g0 c(Context context, com.disney.wdpro.commons.utils.l lVar) {
        return new g0(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
