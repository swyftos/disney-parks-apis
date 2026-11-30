package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.ResortDlrDelegateAdapter;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c8 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<ResortDlrDelegateAdapter> dlrDelegateAdapterProvider;
    private final m7 module;
    private final tk0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;
    private final tk0.j<ResortHybridEnvironment> resortHybridEnvironmentProvider;

    private c8(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<ResortDlrDelegateAdapter> jVar3, tk0.j<ResortHybridEnvironment> jVar4) {
        this.module = m7Var;
        this.contextProvider = jVar;
        this.recyclerViewAnalyticsModelProvider = jVar2;
        this.dlrDelegateAdapterProvider = jVar3;
        this.resortHybridEnvironmentProvider = jVar4;
    }

    public static c8 a(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<ResortDlrDelegateAdapter> jVar3, tk0.j<ResortHybridEnvironment> jVar4) {
        return new c8(m7Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.commons.adapter.c c(m7 m7Var, Context context, com.disney.wdpro.support.recyclerview.d dVar, ResortDlrDelegateAdapter resortDlrDelegateAdapter, ResortHybridEnvironment resortHybridEnvironment) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(m7Var.M(context, dVar, resortDlrDelegateAdapter, resortHybridEnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get(), (ResortDlrDelegateAdapter) this.dlrDelegateAdapterProvider.get(), (ResortHybridEnvironment) this.resortHybridEnvironmentProvider.get());
    }
}
