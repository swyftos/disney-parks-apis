package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.DiningDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class ib implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<DiningDelegateAdapter> diningDelegateAdapterProvider;
    private final gb module;
    private final jm0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private ib(gb gbVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar2, jm0.j<DiningDelegateAdapter> jVar3) {
        this.module = gbVar;
        this.contextProvider = jVar;
        this.recyclerViewAnalyticsModelProvider = jVar2;
        this.diningDelegateAdapterProvider = jVar3;
    }

    public static ib a(gb gbVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar2, jm0.j<DiningDelegateAdapter> jVar3) {
        return new ib(gbVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(gb gbVar, Context context, com.disney.wdpro.support.recyclerview.d dVar, DiningDelegateAdapter diningDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(gbVar.x(context, dVar, diningDelegateAdapter));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get(), (DiningDelegateAdapter) this.diningDelegateAdapterProvider.get());
    }
}
