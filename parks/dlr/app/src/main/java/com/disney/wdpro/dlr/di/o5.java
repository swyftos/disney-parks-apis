package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class o5 implements tk0.e<CardSource> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<com.disney.wdpro.support.badging.u> badgeCounterViewModelProvider;
    private final tk0.j<Context> contextProvider;
    private final j5 module;
    private final tk0.j<com.disney.wdpro.park.util.o> parkLibLocalizationUtilsProvider;
    private final tk0.j<PhotoPassDashboardManagerImpl> photoPassDashboardManagerProvider;

    private o5(j5 j5Var, tk0.j<Context> jVar, tk0.j<PhotoPassDashboardManagerImpl> jVar2, tk0.j<com.disney.wdpro.support.badging.u> jVar3, tk0.j<com.disney.wdpro.park.util.o> jVar4, tk0.j<com.disney.wdpro.park.analytics.f> jVar5) {
        this.module = j5Var;
        this.contextProvider = jVar;
        this.photoPassDashboardManagerProvider = jVar2;
        this.badgeCounterViewModelProvider = jVar3;
        this.parkLibLocalizationUtilsProvider = jVar4;
        this.analyticsUtilProvider = jVar5;
    }

    public static o5 a(j5 j5Var, tk0.j<Context> jVar, tk0.j<PhotoPassDashboardManagerImpl> jVar2, tk0.j<com.disney.wdpro.support.badging.u> jVar3, tk0.j<com.disney.wdpro.park.util.o> jVar4, tk0.j<com.disney.wdpro.park.analytics.f> jVar5) {
        return new o5(j5Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static CardSource c(j5 j5Var, Context context, PhotoPassDashboardManagerImpl photoPassDashboardManagerImpl, com.disney.wdpro.support.badging.u uVar, com.disney.wdpro.park.util.o oVar, com.disney.wdpro.park.analytics.f fVar) {
        return (CardSource) tk0.i.e(j5Var.e(context, photoPassDashboardManagerImpl, uVar, oVar, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (Context) this.contextProvider.get(), (PhotoPassDashboardManagerImpl) this.photoPassDashboardManagerProvider.get(), (com.disney.wdpro.support.badging.u) this.badgeCounterViewModelProvider.get(), (com.disney.wdpro.park.util.o) this.parkLibLocalizationUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
