package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.detail.config.x1;
import com.disney.wdpro.facilityui.util.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements im0.b<c> {
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final jm0.j<u> facilityLocationRuleProvider;
    private final jm0.j<v> facilityStatusRuleProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final jm0.j<x1> finderDetailConfigurationProvider;
    private final jm0.j<l0> schedulesFilterProvider;
    private final jm0.j<x> timeProvider;

    public static void a(c cVar, com.disney.wdpro.facilityui.manager.k kVar) {
        cVar.facetCategoryConfig = kVar;
    }

    public static void b(c cVar, u uVar) {
        cVar.facilityLocationRule = uVar;
    }

    public static void c(c cVar, v vVar) {
        cVar.facilityStatusRule = vVar;
    }

    public static void d(c cVar, com.disney.wdpro.facilityui.manager.m mVar) {
        cVar.facilityTypeContainer = mVar;
    }

    public static void e(c cVar, x1 x1Var) {
        cVar.finderDetailConfiguration = x1Var;
    }

    public static void f(c cVar, l0 l0Var) {
        cVar.schedulesFilter = l0Var;
    }

    public static void g(c cVar, x xVar) {
        cVar.time = xVar;
    }
}
