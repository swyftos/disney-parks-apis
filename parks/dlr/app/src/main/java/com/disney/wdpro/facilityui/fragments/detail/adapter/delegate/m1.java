package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class m1 implements sk0.b<k1> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;

    public static void a(k1 k1Var, com.disney.wdpro.analytics.k kVar) {
        k1Var.analyticsHelper = kVar;
    }

    public static void b(k1 k1Var, Context context) {
        k1Var.context = context;
    }

    public static void c(k1 k1Var, com.disney.wdpro.analytics.o oVar) {
        k1Var.crashHelper = oVar;
    }
}
