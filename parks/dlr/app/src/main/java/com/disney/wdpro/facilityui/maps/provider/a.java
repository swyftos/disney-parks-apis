package com.disney.wdpro.facilityui.maps.provider;

import android.view.View;
import com.disney.wdpro.commons.utils.p;
import com.google.common.collect.w0;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface a extends com.disney.wdpro.facilityui.maps.provider.b {

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.provider.a$a, reason: collision with other inner class name */
    public interface InterfaceC0017a {
        View getInfoWindow(po.d dVar);

        View i();
    }

    public interface b {
        void k(po.d dVar);
    }

    void followUser(boolean z);

    void reloadWaitTimes(com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);

    void setFacilities(w0<p, x> w0Var);

    void setOnFacilitySelectedListener(po.e eVar);

    void showFacilityPin();
}
