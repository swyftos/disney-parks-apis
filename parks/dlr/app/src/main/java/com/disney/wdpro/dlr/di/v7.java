package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableAttractionDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class v7 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<Context> contextProvider;
    private final m7 module;
    private final tk0.j<NonBookableAttractionDelegateAdapter> nonBookableAttractionDelegateAdapterProvider;
    private final tk0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private v7(m7 m7Var, tk0.j<Context> jVar, tk0.j<NonBookableAttractionDelegateAdapter> jVar2, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        this.module = m7Var;
        this.contextProvider = jVar;
        this.nonBookableAttractionDelegateAdapterProvider = jVar2;
        this.recyclerViewAnalyticsModelProvider = jVar3;
    }

    public static v7 a(m7 m7Var, tk0.j<Context> jVar, tk0.j<NonBookableAttractionDelegateAdapter> jVar2, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        return new v7(m7Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(m7 m7Var, Context context, NonBookableAttractionDelegateAdapter nonBookableAttractionDelegateAdapter, com.disney.wdpro.support.recyclerview.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(m7Var.F(context, nonBookableAttractionDelegateAdapter, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (NonBookableAttractionDelegateAdapter) this.nonBookableAttractionDelegateAdapterProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get());
    }
}
