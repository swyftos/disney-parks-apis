package com.disney.wdpro.dlr.di;

import com.disney.wdpro.my_plans_ui.adapter.ResortDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b8 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final m7 module;
    private final tk0.j<com.disney.wdpro.support.recyclerview.d> myPlansCardAnalyticsModelProvider;
    private final tk0.j<ResortDelegateAdapter> resortDelegateAdapterProvider;
    private final tk0.j<com.disney.wdpro.support.recyclerview.f> resortNavigationEntryProvider;

    private b8(m7 m7Var, tk0.j<ResortDelegateAdapter> jVar, tk0.j<com.disney.wdpro.support.recyclerview.f> jVar2, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        this.module = m7Var;
        this.resortDelegateAdapterProvider = jVar;
        this.resortNavigationEntryProvider = jVar2;
        this.myPlansCardAnalyticsModelProvider = jVar3;
    }

    public static b8 a(m7 m7Var, tk0.j<ResortDelegateAdapter> jVar, tk0.j<com.disney.wdpro.support.recyclerview.f> jVar2, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        return new b8(m7Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(m7 m7Var, ResortDelegateAdapter resortDelegateAdapter, com.disney.wdpro.support.recyclerview.f fVar, com.disney.wdpro.support.recyclerview.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(m7Var.L(resortDelegateAdapter, fVar, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (ResortDelegateAdapter) this.resortDelegateAdapterProvider.get(), (com.disney.wdpro.support.recyclerview.f) this.resortNavigationEntryProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.myPlansCardAnalyticsModelProvider.get());
    }
}
