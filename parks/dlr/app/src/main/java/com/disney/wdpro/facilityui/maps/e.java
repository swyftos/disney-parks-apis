package com.disney.wdpro.facilityui.maps;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;
import java.util.List;
import ro.a0;
import ro.y;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class e implements sk0.b<d> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.i> facetCategoryConfigProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailNavigationProvider;
    private final tk0.j<u> facilityLocationRuleProvider;
    private final tk0.j<v> facilityStatusRuleProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<List<a0>> propertiesProvider;
    private final tk0.j<y> sorterProvider;
    private final tk0.j<x> timeProvider;

    public static void a(d dVar, com.disney.wdpro.analytics.k kVar) {
        dVar.analyticsHelper = kVar;
    }

    public static void b(d dVar, com.disney.wdpro.facilityui.manager.i iVar) {
        dVar.facetCategoryConfig = iVar;
    }

    public static void c(d dVar, y0 y0Var) {
        dVar.facilityConfig = y0Var;
    }

    public static void d(d dVar, com.disney.wdpro.facilityui.fragments.finder.d dVar2) {
        dVar.facilityDetailNavigationProvider = dVar2;
    }

    public static void e(d dVar, u uVar) {
        dVar.facilityLocationRule = uVar;
    }

    public static void f(d dVar, v vVar) {
        dVar.facilityStatusRule = vVar;
    }

    public static void g(d dVar, com.disney.wdpro.commons.utils.l lVar) {
        dVar.glueTextUtil = lVar;
    }

    public static void h(d dVar, LiveConfigurations liveConfigurations) {
        dVar.liveConfigurations = liveConfigurations;
    }

    public static void i(d dVar, List<a0> list) {
        dVar.properties = list;
    }

    public static void j(d dVar, y yVar) {
        dVar.sorter = yVar;
    }

    public static void k(d dVar, x xVar) {
        dVar.time = xVar;
    }
}
