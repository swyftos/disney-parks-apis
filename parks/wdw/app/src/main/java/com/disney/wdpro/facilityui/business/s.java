package com.disney.wdpro.facilityui.business;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements jm0.e<r> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private s(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static s a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new s(jVar, jVar2);
    }

    public static r c(Context context, com.disney.wdpro.commons.utils.l lVar) {
        return new r(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
