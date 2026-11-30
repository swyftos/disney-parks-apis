package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.detail.config.z1;
import com.disney.wdpro.facilityui.util.i0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class d implements sk0.b<c> {
    private final tk0.j<com.disney.wdpro.facilityui.manager.i> facetCategoryConfigProvider;
    private final tk0.j<u> facilityLocationRuleProvider;
    private final tk0.j<v> facilityStatusRuleProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.k> facilityTypeContainerProvider;
    private final tk0.j<z1> finderDetailConfigurationProvider;
    private final tk0.j<i0> schedulesFilterProvider;
    private final tk0.j<x> timeProvider;

    public static void a(c cVar, com.disney.wdpro.facilityui.manager.i iVar) {
        cVar.facetCategoryConfig = iVar;
    }

    public static void b(c cVar, u uVar) {
        cVar.facilityLocationRule = uVar;
    }

    public static void c(c cVar, v vVar) {
        cVar.facilityStatusRule = vVar;
    }

    public static void d(c cVar, com.disney.wdpro.facilityui.manager.k kVar) {
        cVar.facilityTypeContainer = kVar;
    }

    public static void e(c cVar, z1 z1Var) {
        cVar.finderDetailConfiguration = z1Var;
    }

    public static void f(c cVar, i0 i0Var) {
        cVar.schedulesFilter = i0Var;
    }

    public static void g(c cVar, x xVar) {
        cVar.time = xVar;
    }
}
