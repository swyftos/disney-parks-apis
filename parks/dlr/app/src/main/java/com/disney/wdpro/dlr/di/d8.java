package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.ResortDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class d8 implements tk0.e<ResortDelegateAdapter.ResortDelegateAdapterConfiguration> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final m7 module;

    private d8(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.module = m7Var;
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static d8 a(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new d8(m7Var, jVar, jVar2);
    }

    public static ResortDelegateAdapter.ResortDelegateAdapterConfiguration c(m7 m7Var, Context context, com.disney.wdpro.analytics.k kVar) {
        return (ResortDelegateAdapter.ResortDelegateAdapterConfiguration) tk0.i.e(m7Var.N(context, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortDelegateAdapter.ResortDelegateAdapterConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
