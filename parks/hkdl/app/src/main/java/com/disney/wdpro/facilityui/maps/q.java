package com.disney.wdpro.facilityui.maps;

import com.disney.wdpro.facilityui.fragments.y0;
import javax.inject.Named;
import q80.a0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q implements bl0.b<p> {
    public static void a(p pVar, y0 y0Var) {
        pVar.facilityConfig = y0Var;
    }

    @Named("launcherRegistration")
    public static void b(p pVar, n70.g gVar) {
        pVar.launcherRegistration = gVar;
    }

    public static void c(p pVar, com.disney.wdpro.commons.monitor.l lVar) {
        pVar.locationMonitor = lVar;
    }

    @Named("locationSettingsDefault")
    public static void d(p pVar, q80.m mVar) {
        pVar.locationSettings = mVar;
    }

    public static void e(p pVar, a0 a0Var) {
        pVar.permissionsUtil = a0Var;
    }
}
