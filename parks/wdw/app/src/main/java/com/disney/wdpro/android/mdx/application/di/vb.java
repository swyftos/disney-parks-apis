package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.ResortDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class vb implements jm0.e<ResortDelegateAdapter.ResortDelegateAdapterConfiguration> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final gb module;

    private vb(gb gbVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.module = gbVar;
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static vb a(gb gbVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new vb(gbVar, jVar, jVar2);
    }

    public static ResortDelegateAdapter.ResortDelegateAdapterConfiguration c(gb gbVar, Context context, com.disney.wdpro.analytics.k kVar) {
        return (ResortDelegateAdapter.ResortDelegateAdapterConfiguration) jm0.i.e(gbVar.K(context, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortDelegateAdapter.ResortDelegateAdapterConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
