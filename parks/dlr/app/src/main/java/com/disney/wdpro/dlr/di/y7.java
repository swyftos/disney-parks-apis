package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.NonStandardFastPassDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class y7 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<NonStandardFastPassDelegateAdapter> fastPassDelegateAdapterProvider;
    private final m7 module;
    private final tk0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private y7(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<NonStandardFastPassDelegateAdapter> jVar3) {
        this.module = m7Var;
        this.contextProvider = jVar;
        this.recyclerViewAnalyticsModelProvider = jVar2;
        this.fastPassDelegateAdapterProvider = jVar3;
    }

    public static y7 a(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<NonStandardFastPassDelegateAdapter> jVar3) {
        return new y7(m7Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(m7 m7Var, Context context, com.disney.wdpro.support.recyclerview.d dVar, NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(m7Var.I(context, dVar, nonStandardFastPassDelegateAdapter));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get(), (NonStandardFastPassDelegateAdapter) this.fastPassDelegateAdapterProvider.get());
    }
}
