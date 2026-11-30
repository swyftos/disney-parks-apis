package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.TruncatedDlrResortDelegateAdapter;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f8 implements tk0.e<TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final m7 module;
    private final tk0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;
    private final tk0.j<ResortHybridEnvironment> resortHybridEnvironmentProvider;

    private f8(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<ResortHybridEnvironment> jVar3) {
        this.module = m7Var;
        this.contextProvider = jVar;
        this.recyclerViewAnalyticsModelProvider = jVar2;
        this.resortHybridEnvironmentProvider = jVar3;
    }

    public static f8 a(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<ResortHybridEnvironment> jVar3) {
        return new f8(m7Var, jVar, jVar2, jVar3);
    }

    public static TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration c(m7 m7Var, Context context, com.disney.wdpro.support.recyclerview.d dVar, ResortHybridEnvironment resortHybridEnvironment) {
        return (TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration) tk0.i.e(m7Var.Q(context, dVar, resortHybridEnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get(), (ResortHybridEnvironment) this.resortHybridEnvironmentProvider.get());
    }
}
