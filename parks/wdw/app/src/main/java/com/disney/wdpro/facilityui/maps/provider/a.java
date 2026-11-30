package com.disney.wdpro.facilityui.maps.provider;

import android.view.View;
import com.disney.wdpro.commons.utils.p;
import com.google.common.collect.z0;
import gp.x;

/* JADX INFO: loaded from: classes3.dex */
public interface a extends com.disney.wdpro.facilityui.maps.provider.b {

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.provider.a$a, reason: collision with other inner class name */
    public interface InterfaceC0022a {
        View getInfoWindow(ep.d dVar);

        View m();
    }

    public interface b {
        void s(ep.d dVar);
    }

    void followUser(boolean z);

    void reloadWaitTimes(com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);

    void setFacilities(z0<p, x> z0Var);

    void setOnFacilitySelectedListener(ep.e eVar);

    void showFacilityPin();
}
