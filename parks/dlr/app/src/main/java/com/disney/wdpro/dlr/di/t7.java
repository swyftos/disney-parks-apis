package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.HotelBenefitDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class t7 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<HotelBenefitDelegateAdapter> delegateAdapterProvider;
    private final m7 module;
    private final tk0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private t7(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<HotelBenefitDelegateAdapter> jVar3) {
        this.module = m7Var;
        this.contextProvider = jVar;
        this.recyclerViewAnalyticsModelProvider = jVar2;
        this.delegateAdapterProvider = jVar3;
    }

    public static t7 a(m7 m7Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.support.recyclerview.d> jVar2, tk0.j<HotelBenefitDelegateAdapter> jVar3) {
        return new t7(m7Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(m7 m7Var, Context context, com.disney.wdpro.support.recyclerview.d dVar, HotelBenefitDelegateAdapter hotelBenefitDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(m7Var.D(context, dVar, hotelBenefitDelegateAdapter));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get(), (HotelBenefitDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
