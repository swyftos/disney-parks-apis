package com.disney.wdpro.facilityui.business;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements jm0.e<i0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private j0(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static j0 a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new j0(jVar, jVar2);
    }

    public static i0 c(Context context, com.disney.wdpro.commons.utils.l lVar) {
        return new i0(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
