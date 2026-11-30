package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.my_plans_ui.adapter.ResortDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class ub implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final gb module;
    private final jm0.j<com.disney.wdpro.support.recyclerview.d> myPlansCardAnalyticsModelProvider;
    private final jm0.j<ResortDelegateAdapter> resortDelegateAdapterProvider;
    private final jm0.j<com.disney.wdpro.support.recyclerview.f> resortNavigationEntryProvider;

    private ub(gb gbVar, jm0.j<ResortDelegateAdapter> jVar, jm0.j<com.disney.wdpro.support.recyclerview.f> jVar2, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        this.module = gbVar;
        this.resortDelegateAdapterProvider = jVar;
        this.resortNavigationEntryProvider = jVar2;
        this.myPlansCardAnalyticsModelProvider = jVar3;
    }

    public static ub a(gb gbVar, jm0.j<ResortDelegateAdapter> jVar, jm0.j<com.disney.wdpro.support.recyclerview.f> jVar2, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        return new ub(gbVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(gb gbVar, ResortDelegateAdapter resortDelegateAdapter, com.disney.wdpro.support.recyclerview.f fVar, com.disney.wdpro.support.recyclerview.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(gbVar.J(resortDelegateAdapter, fVar, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (ResortDelegateAdapter) this.resortDelegateAdapterProvider.get(), (com.disney.wdpro.support.recyclerview.f) this.resortNavigationEntryProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.myPlansCardAnalyticsModelProvider.get());
    }
}
