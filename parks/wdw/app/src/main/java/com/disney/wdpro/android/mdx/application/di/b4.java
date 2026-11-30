package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class b4 implements jm0.e<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.util.i> extendedScheduleUIHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final k3 module;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private b4(k3 k3Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<com.disney.wdpro.facilityui.util.i> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        this.module = k3Var;
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.extendedScheduleUIHelperProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static b4 a(k3 k3Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<com.disney.wdpro.facilityui.util.i> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        return new b4(k3Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0 c(k3 k3Var, Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.util.i iVar, com.disney.wdpro.commons.utils.l lVar) {
        return (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0) jm0.i.e(k3Var.u(context, xVar, iVar, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (com.disney.wdpro.facilityui.util.i) this.extendedScheduleUIHelperProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
