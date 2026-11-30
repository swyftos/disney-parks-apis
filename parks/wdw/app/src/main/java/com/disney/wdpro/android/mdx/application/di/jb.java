package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.EECDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class jb implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<EECDelegateAdapter> eecDelegateAdapterProvider;
    private final gb module;
    private final jm0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private jb(gb gbVar, jm0.j<Context> jVar, jm0.j<EECDelegateAdapter> jVar2, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        this.module = gbVar;
        this.contextProvider = jVar;
        this.eecDelegateAdapterProvider = jVar2;
        this.recyclerViewAnalyticsModelProvider = jVar3;
    }

    public static jb a(gb gbVar, jm0.j<Context> jVar, jm0.j<EECDelegateAdapter> jVar2, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        return new jb(gbVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(gb gbVar, Context context, EECDelegateAdapter eECDelegateAdapter, com.disney.wdpro.support.recyclerview.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(gbVar.y(context, eECDelegateAdapter, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (EECDelegateAdapter) this.eecDelegateAdapterProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get());
    }
}
