package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.FDSDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class kb implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<FDSDelegateAdapter> delegateAdapterProvider;
    private final gb module;
    private final jm0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private kb(gb gbVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar2, jm0.j<FDSDelegateAdapter> jVar3) {
        this.module = gbVar;
        this.contextProvider = jVar;
        this.recyclerViewAnalyticsModelProvider = jVar2;
        this.delegateAdapterProvider = jVar3;
    }

    public static kb a(gb gbVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar2, jm0.j<FDSDelegateAdapter> jVar3) {
        return new kb(gbVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(gb gbVar, Context context, com.disney.wdpro.support.recyclerview.d dVar, FDSDelegateAdapter fDSDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(gbVar.z(context, dVar, fDSDelegateAdapter));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get(), (FDSDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
