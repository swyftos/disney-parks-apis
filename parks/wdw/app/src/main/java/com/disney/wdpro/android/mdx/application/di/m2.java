package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: classes32.dex */
public final class m2 implements jm0.e<CardSource> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<com.disney.wdpro.support.badging.u> badgeCounterViewModelProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.park.util.o> localizationUtilsProvider;
    private final g2 module;
    private final jm0.j<PhotoPassDashboardManagerImpl> photoPassDashboardManagerProvider;

    private m2(g2 g2Var, jm0.j<Context> jVar, jm0.j<PhotoPassDashboardManagerImpl> jVar2, jm0.j<com.disney.wdpro.support.badging.u> jVar3, jm0.j<com.disney.wdpro.park.analytics.f> jVar4, jm0.j<com.disney.wdpro.park.util.o> jVar5) {
        this.module = g2Var;
        this.contextProvider = jVar;
        this.photoPassDashboardManagerProvider = jVar2;
        this.badgeCounterViewModelProvider = jVar3;
        this.analyticsUtilProvider = jVar4;
        this.localizationUtilsProvider = jVar5;
    }

    public static m2 a(g2 g2Var, jm0.j<Context> jVar, jm0.j<PhotoPassDashboardManagerImpl> jVar2, jm0.j<com.disney.wdpro.support.badging.u> jVar3, jm0.j<com.disney.wdpro.park.analytics.f> jVar4, jm0.j<com.disney.wdpro.park.util.o> jVar5) {
        return new m2(g2Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static CardSource c(g2 g2Var, Context context, PhotoPassDashboardManagerImpl photoPassDashboardManagerImpl, com.disney.wdpro.support.badging.u uVar, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.park.util.o oVar) {
        return (CardSource) jm0.i.e(g2Var.f(context, photoPassDashboardManagerImpl, uVar, fVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (Context) this.contextProvider.get(), (PhotoPassDashboardManagerImpl) this.photoPassDashboardManagerProvider.get(), (com.disney.wdpro.support.badging.u) this.badgeCounterViewModelProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (com.disney.wdpro.park.util.o) this.localizationUtilsProvider.get());
    }
}
