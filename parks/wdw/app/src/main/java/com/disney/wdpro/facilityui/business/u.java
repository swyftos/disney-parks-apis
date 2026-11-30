package com.disney.wdpro.facilityui.business;

import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class u {
    public static final int LOCATION_FOR_LIST = 1;
    public static final int LOCATION_FOR_LIST_DETAIL = 3;
    public static final int LOCATION_FOR_MAP = 0;
    public static final int LOCATION_FOR_MAP_DETAIL = 2;
    private List<gp.b0> themeParks;

    @Inject
    public u(List<gp.b0> list) {
        List<gp.b0> listB = com.disney.wdpro.facilityui.util.g0.b(list);
        this.themeParks = listB;
        if (listB.isEmpty()) {
            throw new IllegalStateException("App has no theme parks");
        }
    }

    private static String b(gp.x xVar, boolean z) {
        String ancestorThemePark = xVar.getAncestorThemePark();
        if (z && !com.google.common.base.y.b(xVar.getAncestorThemePark()) && !com.google.common.base.y.b(xVar.getAncestorLand())) {
            ancestorThemePark = xVar.getAncestorThemePark() + "\n" + xVar.getAncestorLand();
        }
        return (String) com.disney.wdpro.facilityui.adapters.d.c(ancestorThemePark, xVar.getAncestorWaterPark(), xVar.getAncestorResort(), xVar.getAncestorEntertainmentVenue(), "");
    }

    private String d(gp.x xVar, int i) {
        if (xVar instanceof gp.v) {
            return ((gp.v) xVar).e(i);
        }
        return xVar instanceof gp.d ? a((gp.d) xVar) : "";
    }

    public String a(gp.d dVar) {
        String strB = b(dVar, true);
        if (com.google.common.base.y.b(dVar.b())) {
            return strB;
        }
        return strB + ", " + dVar.b();
    }

    public String c(gp.x xVar, int i) {
        return d(xVar, i);
    }
}
