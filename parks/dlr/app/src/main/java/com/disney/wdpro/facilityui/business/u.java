package com.disney.wdpro.facilityui.business;

import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class u {
    public static final int LOCATION_FOR_LIST = 1;
    public static final int LOCATION_FOR_LIST_DETAIL = 3;
    public static final int LOCATION_FOR_MAP = 0;
    public static final int LOCATION_FOR_MAP_DETAIL = 2;
    private List<ro.a0> themeParks;

    @Inject
    public u(List<ro.a0> list) {
        List<ro.a0> listB = com.disney.wdpro.facilityui.util.d0.b(list);
        this.themeParks = listB;
        if (listB.isEmpty()) {
            throw new IllegalStateException("App has no theme parks");
        }
    }

    private static String b(ro.x xVar, boolean z) {
        String ancestorThemePark = xVar.getAncestorThemePark();
        if (z && !com.google.common.base.y.b(xVar.getAncestorThemePark()) && !com.google.common.base.y.b(xVar.getAncestorLand())) {
            ancestorThemePark = xVar.getAncestorThemePark() + "\n" + xVar.getAncestorLand();
        }
        return (String) com.disney.wdpro.facilityui.adapters.d.c(ancestorThemePark, xVar.getAncestorWaterPark(), xVar.getAncestorResort(), xVar.getAncestorEntertainmentVenue(), "");
    }

    private String d(ro.x xVar, int i) {
        if (xVar instanceof ro.v) {
            return ((ro.v) xVar).e(i);
        }
        return xVar instanceof ro.d ? a((ro.d) xVar) : "";
    }

    public String a(ro.d dVar) {
        String strB = b(dVar, true);
        if (com.google.common.base.y.b(dVar.b())) {
            return strB;
        }
        return strB + ", " + dVar.b();
    }

    public String c(ro.x xVar, int i) {
        return d(xVar, i);
    }
}
