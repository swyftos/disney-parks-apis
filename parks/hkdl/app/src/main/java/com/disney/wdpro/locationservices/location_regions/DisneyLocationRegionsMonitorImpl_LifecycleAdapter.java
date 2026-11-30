package com.disney.wdpro.locationservices.location_regions;

import androidx.lifecycle.e0;
import androidx.lifecycle.q0;
import androidx.lifecycle.r;
import androidx.lifecycle.u;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class DisneyLocationRegionsMonitorImpl_LifecycleAdapter implements r {
    final DisneyLocationRegionsMonitorImpl mReceiver;

    DisneyLocationRegionsMonitorImpl_LifecycleAdapter(DisneyLocationRegionsMonitorImpl disneyLocationRegionsMonitorImpl) {
        this.mReceiver = disneyLocationRegionsMonitorImpl;
    }

    public void callMethods(e0 e0Var, u.a aVar, boolean z, q0 q0Var) {
        boolean z2 = q0Var != null;
        if (!z && aVar == u.a.ON_RESUME) {
            if (!z2 || q0Var.a("startTracking", 1)) {
                this.mReceiver.startTracking();
            }
        }
    }
}
