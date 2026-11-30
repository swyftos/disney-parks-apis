package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 implements im0.b<k1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;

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
