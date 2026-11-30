package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w2 implements bl0.b<v2> {
    public static void a(v2 v2Var, nt.l lVar) {
        v2Var.infoWindowAdapter = lVar;
    }

    public static void b(v2 v2Var, LiveConfigurations liveConfigurations) {
        v2Var.liveConfigurations = liveConfigurations;
    }

    public static void c(v2 v2Var, com.disney.wdpro.commons.monitor.l lVar) {
        v2Var.locationMonitor = lVar;
    }

    public static void d(v2 v2Var, androidx.lifecycle.u1.c cVar) {
        v2Var.viewModelFactory = cVar;
    }
}
