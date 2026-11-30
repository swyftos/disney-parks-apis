package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h0 implements bl0.b<g0> {
    public static void a(g0 g0Var, y0 y0Var) {
        g0Var.facilityConfig = y0Var;
    }

    public static void b(g0 g0Var, jt.d dVar) {
        g0Var.facilityDetailNavigationProvider = dVar;
    }

    public static void c(g0 g0Var, qs.u uVar) {
        g0Var.facilityLocationRule = uVar;
    }

    public static void d(g0 g0Var, qs.v vVar) {
        g0Var.facilityStatusRule = vVar;
    }

    public static void e(g0 g0Var, bp.l lVar) {
        g0Var.glueTextUtil = lVar;
    }

    public static void f(g0 g0Var, LiveConfigurations liveConfigurations) {
        g0Var.liveConfigurations = liveConfigurations;
    }

    public static void g(g0 g0Var, com.disney.wdpro.commons.monitor.l lVar) {
        g0Var.locationMonitor = lVar;
    }

    public static void h(g0 g0Var, androidx.lifecycle.u1.c cVar) {
        g0Var.viewModelFactory = cVar;
    }
}
