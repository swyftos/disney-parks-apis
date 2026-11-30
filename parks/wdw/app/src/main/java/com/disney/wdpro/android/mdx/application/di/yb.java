package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.my_plans_ui.adapter.TruncatedResortDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class yb implements jm0.e<TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration> {
    private final gb module;
    private final jm0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;
    private final jm0.j<com.disney.wdpro.support.recyclerview.f> resortNavigationEntryProvider;

    private yb(gb gbVar, jm0.j<com.disney.wdpro.support.recyclerview.f> jVar, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar2) {
        this.module = gbVar;
        this.resortNavigationEntryProvider = jVar;
        this.recyclerViewAnalyticsModelProvider = jVar2;
    }

    public static yb a(gb gbVar, jm0.j<com.disney.wdpro.support.recyclerview.f> jVar, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar2) {
        return new yb(gbVar, jVar, jVar2);
    }

    public static TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration c(gb gbVar, com.disney.wdpro.support.recyclerview.f fVar, com.disney.wdpro.support.recyclerview.d dVar) {
        return (TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration) jm0.i.e(gbVar.N(fVar, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration get() {
        return c(this.module, (com.disney.wdpro.support.recyclerview.f) this.resortNavigationEntryProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get());
    }
}
