package com.disney.wdpro.facilityui.maps;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;
import gp.b0;
import gp.y;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements im0.b<d> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailNavigationProvider;
    private final jm0.j<u> facilityLocationRuleProvider;
    private final jm0.j<v> facilityStatusRuleProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<List<b0>> propertiesProvider;
    private final jm0.j<y> sorterProvider;
    private final jm0.j<x> timeProvider;

    public static void a(d dVar, com.disney.wdpro.analytics.k kVar) {
        dVar.analyticsHelper = kVar;
    }

    public static void b(d dVar, com.disney.wdpro.facilityui.manager.k kVar) {
        dVar.facetCategoryConfig = kVar;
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

    public static void i(d dVar, List<b0> list) {
        dVar.properties = list;
    }

    public static void j(d dVar, y yVar) {
        dVar.sorter = yVar;
    }

    public static void k(d dVar, x xVar) {
        dVar.time = xVar;
    }
}
