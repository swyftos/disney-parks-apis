package qs;

import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class u {
    private List<au.a0> themeParks;

    @Inject
    public u(List<au.a0> list) {
        List<au.a0> listB = gu.f0.b(list);
        this.themeParks = listB;
        if (listB.isEmpty()) {
            throw new IllegalStateException("App has no theme parks");
        }
    }

    private static String b(au.x xVar, boolean z) {
        String ancestorThemePark = xVar.getAncestorThemePark();
        if (z && !com.google.common.base.v.b(xVar.getAncestorThemePark()) && !com.google.common.base.v.b(xVar.getAncestorLand())) {
            ancestorThemePark = xVar.getAncestorThemePark() + "\n" + xVar.getAncestorLand();
        }
        return (String) ns.d.c(ancestorThemePark, xVar.getAncestorWaterPark(), xVar.getAncestorResort(), xVar.getAncestorEntertainmentVenue(), "");
    }

    private String d(au.x xVar, int i) {
        if (xVar instanceof au.v) {
            return ((au.v) xVar).e(i);
        }
        return xVar instanceof au.d ? a((au.d) xVar) : "";
    }

    public String a(au.d dVar) {
        String strB = b(dVar, true);
        if (com.google.common.base.v.b(dVar.b())) {
            return strB;
        }
        return strB + ", " + dVar.b();
    }

    public String c(au.x xVar, int i) {
        return d(xVar, i);
    }
}
