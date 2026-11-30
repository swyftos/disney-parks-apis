package com.disney.wdpro.facilityui.business;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements jm0.e<d0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private e0(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static e0 a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new e0(jVar, jVar2);
    }

    public static d0 c(Context context) {
        return new d0(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d0 get() {
        d0 d0VarC = c((Context) this.contextProvider.get());
        f0.a(d0VarC, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return d0VarC;
    }
}
