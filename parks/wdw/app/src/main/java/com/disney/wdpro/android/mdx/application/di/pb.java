package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class pb implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<Context> contextProvider;
    private final gb module;
    private final jm0.j<NonBookableDelegateAdapter> nonBookableDelegateAdapterProvider;
    private final jm0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private pb(gb gbVar, jm0.j<Context> jVar, jm0.j<NonBookableDelegateAdapter> jVar2, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        this.module = gbVar;
        this.contextProvider = jVar;
        this.nonBookableDelegateAdapterProvider = jVar2;
        this.recyclerViewAnalyticsModelProvider = jVar3;
    }

    public static pb a(gb gbVar, jm0.j<Context> jVar, jm0.j<NonBookableDelegateAdapter> jVar2, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        return new pb(gbVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(gb gbVar, Context context, NonBookableDelegateAdapter nonBookableDelegateAdapter, com.disney.wdpro.support.recyclerview.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(gbVar.E(context, nonBookableDelegateAdapter, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (NonBookableDelegateAdapter) this.nonBookableDelegateAdapterProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get());
    }
}
