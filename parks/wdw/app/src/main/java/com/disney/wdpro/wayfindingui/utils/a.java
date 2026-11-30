package com.disney.wdpro.wayfindingui.utils;

import android.location.Location;
import com.disney.wdpro.facility.model.Facility;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes30.dex */
public final class a {
    private static long a(com.disney.wdpro.wayfinding.model.d dVar, int i) {
        List<com.disney.wdpro.wayfinding.model.e> listO = dVar.o();
        long j = 0;
        long j2 = 0;
        for (int i2 = 0; i2 < listO.size(); i2++) {
            long jD = listO.get(i2).d();
            j += jD;
            if (i2 >= i) {
                jD = 0;
            }
            j2 += jD;
        }
        if (j == 0) {
            return 0L;
        }
        return (j2 * 100) / j;
    }

    private static String b(String str) {
        return str == null ? "" : str.replaceAll("[^\\p{ASCII}]", "");
    }

    public static void c(com.disney.wdpro.analytics.k kVar, int i, String str, Facility facility, Facility facility2) {
        String str2;
        if (i == r90.i.cb_operating_hours_closing_at) {
            str2 = "Closing Soon";
        } else if (i == r90.i.cb_operating_hours_opening_at) {
            str2 = "Opening Soon";
        } else if (i == r90.i.cb_operating_hours_reopening_at) {
            str2 = "Reopening At";
        } else if (i == r90.i.cb_operating_hours_closed) {
            str2 = "Closed Now";
        } else {
            str2 = i == r90.i.cb_operating_hours_now_closed ? "Closed" : "";
        }
        Map mapR = kVar.r();
        mapR.put("alert.title", str2);
        mapR.put("alert.message", str);
        mapR.put("origin", b(facility.getName()));
        mapR.put("destination", b(facility2.getName()));
        kVar.b("User Alert", mapR);
    }

    public static void d(com.disney.wdpro.analytics.k kVar) {
        Map mapR = kVar.r();
        mapR.put("link.category", "Wayfind");
        kVar.b("FindAnotherDestination", mapR);
    }

    public static void e(com.disney.wdpro.analytics.k kVar) {
        Map mapR = kVar.r();
        mapR.put("link.category", "Wayfind");
        kVar.b("ImDone", mapR);
    }

    public static void f(com.disney.wdpro.analytics.k kVar, boolean z, String str, Facility facility) {
        Map mapR = kVar.r();
        mapR.put("link.category", "Wayfind");
        mapR.put("loc.search", str);
        mapR.put("destination", b(facility.getName()));
        kVar.b(z ? "EditOrg" : "EditDest", mapR);
    }

    public static void g(com.disney.wdpro.analytics.k kVar, boolean z) {
        Map mapR = kVar.r();
        mapR.put("link.category", "EnableLoc");
        kVar.b(z ? "Settings" : "NotNow", mapR);
    }

    public static void h(com.disney.wdpro.analytics.k kVar, Facility facility, Facility facility2, com.disney.wdpro.wayfinding.model.d dVar, int i) {
        if (kVar == null || dVar == null) {
            return;
        }
        Map mapR = kVar.r();
        mapR.put("link.category", "Wayfind");
        mapR.put("origin", (facility == null || facility.getName() == null) ? "" : b(facility.getName()));
        mapR.put("destination", (facility2 == null || facility2.getName() == null) ? "" : b(facility2.getName()));
        mapR.put("mode", dVar.m() != null ? dVar.m() : "");
        List<com.disney.wdpro.wayfinding.model.e> listO = dVar.o();
        mapR.put("step", String.format("%d:%d", Integer.valueOf(i + 1), Integer.valueOf(listO != null ? listO.size() : 0)));
        mapR.put("distance", String.valueOf(a(dVar, i)));
        mapR.put("page.detailname", dVar.p() != null ? dVar.p() : "");
        kVar.b("ExpandList", mapR);
    }

    public static void i(com.disney.wdpro.analytics.k kVar, com.disney.wdpro.wayfinding.model.d dVar, Facility facility, Facility facility2, String str) {
        Map mapR = kVar.r();
        mapR.put("link.category", "Wayfind");
        if (facility != null) {
            mapR.put("origin", b(facility.getName()));
        } else {
            mapR.put("origin", "");
        }
        if (facility2 != null) {
            mapR.put("destination", b(facility2.getName()));
        } else {
            mapR.put("destination", "");
        }
        mapR.put("route.type", dVar.m());
        mapR.put("route.time", String.valueOf(dVar.f()));
        kVar.b(str, mapR);
    }

    public static void j(com.disney.wdpro.analytics.k kVar, String str, com.disney.wdpro.wayfinding.model.d dVar, Facility facility, Facility facility2, int i) {
        if (i >= dVar.o().size()) {
            return;
        }
        long jA = a(dVar, i);
        Map mapR = kVar.r();
        mapR.put("link.category", "Wayfind");
        mapR.put("view.type", str);
        mapR.put("origin", b(facility.getName()));
        mapR.put("destination", b(facility2.getName()));
        mapR.put("mode", dVar.m());
        mapR.put("step", String.format("%d:%d", Integer.valueOf(i + 1), Integer.valueOf(dVar.o().size())));
        mapR.put("distance", String.valueOf(jA));
        mapR.put("page.detailname", dVar.p());
        com.disney.wdpro.wayfinding.model.b bVarM = dVar.n(i).m();
        Location location = new Location("stepLoc");
        location.setLongitude(bVarM.lng);
        location.setLatitude(bVarM.lat);
        kVar.p(location, mapR);
        kVar.b("Turn", mapR);
    }

    public static void k(com.disney.wdpro.analytics.k kVar, com.disney.wdpro.wayfinding.model.d dVar, Facility facility, Facility facility2, String str) {
        if (dVar == null || facility == null || facility2 == null) {
            return;
        }
        Map mapR = kVar.r();
        mapR.put("link.category", "Wayfind");
        mapR.put("origin", b(facility.getName()));
        mapR.put("destination", b(facility2.getName()));
        mapR.put("route.type", dVar.m());
        mapR.put("route.time", String.valueOf(dVar.f()));
        kVar.b(str, mapR);
    }

    public static void l(com.disney.wdpro.analytics.k kVar, String str, Facility facility, Facility facility2, com.disney.wdpro.wayfinding.model.d dVar, int i) {
        long jA = a(dVar, i);
        Map mapR = kVar.r();
        mapR.put("link.category", "Wayfind");
        mapR.put("view.type", str);
        mapR.put("origin", b(facility.getName()));
        mapR.put("destination", b(facility2.getName()));
        mapR.put("mode", dVar.m());
        mapR.put("step", String.format("%d:%d", Integer.valueOf(i + 1), Integer.valueOf(dVar.o().size())));
        mapR.put("distance", String.valueOf(jA));
        mapR.put("page.detailname", dVar.p());
        kVar.b("OffPathAbandon", mapR);
    }

    public static void m(com.disney.wdpro.analytics.k kVar, Facility facility, Facility facility2, com.disney.wdpro.wayfinding.model.d dVar, int i) {
        long jA = a(dVar, i);
        Map mapR = kVar.r();
        mapR.put("link.category", "Wayfind");
        mapR.put("view.type", "Map");
        mapR.put("origin", b(facility.getName()));
        mapR.put("destination", b(facility2.getName()));
        mapR.put("mode", dVar.m());
        mapR.put("step", String.format("%d:%d", Integer.valueOf(i + 1), Integer.valueOf(dVar.o().size())));
        mapR.put("distance", String.valueOf(jA));
        mapR.put("page.detailname", dVar.p());
        kVar.b("MidRouteAbandon", mapR);
    }

    public static void n(com.disney.wdpro.analytics.k kVar, String str) {
        Map mapR = kVar.r();
        mapR.put("origin", "None");
        mapR.put("destination", "None");
        kVar.d("tools/wayfinding/getdirections/multiple", str, mapR);
    }

    public static void o(com.disney.wdpro.analytics.k kVar, Facility facility, String str) {
        Map mapR = kVar.r();
        String strB = "None";
        mapR.put("origin", "None");
        if (facility != null && facility.getName() != null && !facility.getName().isEmpty()) {
            strB = b(facility.getName());
        }
        mapR.put("destination", strB);
        kVar.d("tools/wayfinding/getdirections", str, mapR);
    }

    public static void p(com.disney.wdpro.analytics.k kVar, String str, com.disney.wdpro.wayfinding.model.d dVar, Facility facility, Facility facility2, String str2) {
        int size = dVar.o().size();
        Map mapR = kVar.r();
        mapR.put("view.type", str);
        mapR.put("origin", b(facility.getName()));
        mapR.put("destination", b(facility2.getName()));
        mapR.put("step", String.format("%s:%s", Integer.valueOf(size), Integer.valueOf(size)));
        mapR.put("distance", "100%");
        kVar.d("tools/wayfinding/route/end", str2, mapR);
    }

    public static void q(com.disney.wdpro.analytics.k kVar, String str, com.disney.wdpro.wayfinding.model.d dVar, Facility facility, Facility facility2, String str2) {
        if (kVar == null || str == null || dVar == null || str2 == null) {
            return;
        }
        List<com.disney.wdpro.wayfinding.model.e> listO = dVar.o();
        int size = listO != null ? listO.size() : 0;
        Map mapR = kVar.r();
        mapR.put("view.type", str);
        mapR.put("step", "1:" + size);
        mapR.put("distance", "0%");
        mapR.put("origin", (facility == null || facility.getName() == null) ? "" : b(facility.getName()));
        mapR.put("destination", (facility2 == null || facility2.getName() == null) ? "" : b(facility2.getName()));
        mapR.put("page.detailname", dVar.p() != null ? dVar.p() : "");
        mapR.put("mode", dVar.m() != null ? dVar.m() : "");
        kVar.d("tools/wayfinding/route", str2, mapR);
    }

    public static void r(com.disney.wdpro.analytics.k kVar, com.disney.wdpro.wayfinding.model.d dVar, int i, Facility facility, Facility facility2, String str, String str2) {
        Map mapR = kVar.r();
        mapR.put("origin", b(facility.getName()));
        mapR.put("destination", b(facility2.getName()));
        mapR.put("route.results", String.valueOf(i));
        mapR.put("route.type", dVar.m());
        mapR.put("route.time", String.valueOf(dVar.f()));
        mapR.put("view.type", str);
        kVar.d("tools/wayfinding/routeselection", str2, mapR);
    }
}
