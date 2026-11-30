package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.my_plans_ui.adapter.ParkPassDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class z7 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<ParkPassDelegateAdapter> delegateAdapterProvider;
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final m7 module;
    private final tk0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private z7(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<ParkPassDelegateAdapter> jVar3, tk0.j<DLREnvironment> jVar4) {
        this.module = m7Var;
        this.contextProvider = jVar;
        this.recyclerViewAnalyticsModelProvider = jVar2;
        this.delegateAdapterProvider = jVar3;
        this.dlrEnvironmentProvider = jVar4;
    }

    public static z7 a(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<ParkPassDelegateAdapter> jVar3, tk0.j<DLREnvironment> jVar4) {
        return new z7(m7Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.commons.adapter.c c(m7 m7Var, Context context, com.disney.wdpro.support.recyclerview.d dVar, ParkPassDelegateAdapter parkPassDelegateAdapter, DLREnvironment dLREnvironment) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(m7Var.J(context, dVar, parkPassDelegateAdapter, dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get(), (ParkPassDelegateAdapter) this.delegateAdapterProvider.get(), (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
