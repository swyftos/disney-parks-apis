package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableQSRDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class x7 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<Context> contextProvider;
    private final m7 module;
    private final tk0.j<NonBookableQSRDelegateAdapter> nonBookableQSRDelegateAdapterProvider;
    private final tk0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private x7(m7 m7Var, tk0.j<Context> jVar, tk0.j<NonBookableQSRDelegateAdapter> jVar2, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        this.module = m7Var;
        this.contextProvider = jVar;
        this.nonBookableQSRDelegateAdapterProvider = jVar2;
        this.recyclerViewAnalyticsModelProvider = jVar3;
    }

    public static x7 a(m7 m7Var, tk0.j<Context> jVar, tk0.j<NonBookableQSRDelegateAdapter> jVar2, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        return new x7(m7Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(m7 m7Var, Context context, NonBookableQSRDelegateAdapter nonBookableQSRDelegateAdapter, com.disney.wdpro.support.recyclerview.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(m7Var.H(context, nonBookableQSRDelegateAdapter, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (NonBookableQSRDelegateAdapter) this.nonBookableQSRDelegateAdapterProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get());
    }
}
