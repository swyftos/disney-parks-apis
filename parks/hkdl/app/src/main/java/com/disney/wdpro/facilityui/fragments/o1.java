package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o1 implements bl0.b<m1> {
    public static void a(m1 m1Var, qt.h hVar) {
        m1Var.facetCategoryConfig = hVar;
    }

    public static void b(m1 m1Var, y0 y0Var) {
        m1Var.facilityConfig = y0Var;
    }

    public static void c(m1 m1Var, qs.u uVar) {
        m1Var.facilityLocationRule = uVar;
    }

    public static void d(m1 m1Var, qs.v vVar) {
        m1Var.facilityStatusRule = vVar;
    }

    public static void e(m1 m1Var, bp.l lVar) {
        m1Var.glueTextUtil = lVar;
    }

    public static void f(m1 m1Var, LiveConfigurations liveConfigurations) {
        m1Var.liveConfigurations = liveConfigurations;
    }

    public static void g(m1 m1Var, List<au.z> list) {
        m1Var.parkHours = list;
    }

    public static void h(m1 m1Var, js.d0 d0Var) {
        m1Var.schedulesRepository = d0Var;
    }

    public static void i(m1 m1Var, wt.m mVar) {
        m1Var.travelTimeProvider = mVar;
    }
}
