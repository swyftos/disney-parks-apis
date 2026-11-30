package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commons.config.Vendomatic;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class q2 implements tk0.e<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.util.i> extendedScheduleUIHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final a1 module;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<Vendomatic> vendomaticProvider;

    private q2(a1 a1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<Vendomatic> jVar3, tk0.j<com.disney.wdpro.facilityui.util.i> jVar4, tk0.j<com.disney.wdpro.commons.utils.l> jVar5) {
        this.module = a1Var;
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.vendomaticProvider = jVar3;
        this.extendedScheduleUIHelperProvider = jVar4;
        this.glueTextUtilProvider = jVar5;
    }

    public static q2 a(a1 a1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<Vendomatic> jVar3, tk0.j<com.disney.wdpro.facilityui.util.i> jVar4, tk0.j<com.disney.wdpro.commons.utils.l> jVar5) {
        return new q2(a1Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0 c(a1 a1Var, Context context, com.disney.wdpro.commons.x xVar, Vendomatic vendomatic, com.disney.wdpro.facilityui.util.i iVar, com.disney.wdpro.commons.utils.l lVar) {
        return (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0) tk0.i.e(a1Var.R(context, xVar, vendomatic, iVar, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (com.disney.wdpro.facilityui.util.i) this.extendedScheduleUIHelperProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
