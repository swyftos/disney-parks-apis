package com.disney.wdpro.facilityui.fragments;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface y0 {
    com.disney.wdpro.facilityui.manager.h0 getParkHoursConfig();

    default com.disney.wdpro.support.permissions.r getPermissionsDialogs(Context context) {
        com.disney.wdpro.support.permissions.r rVar = new com.disney.wdpro.support.permissions.r();
        jm.f fVar = jm.f.LOCATION;
        rVar.b(fVar, new com.disney.wdpro.support.permissions.p(context.getString(com.disney.wdpro.facilityui.n2.permission_location_title), context.getString(com.disney.wdpro.facilityui.n2.permission_location_message)));
        rVar.a(fVar, new com.disney.wdpro.support.permissions.p((String) null, com.disney.wdpro.commons.utils.m.a(context.getString(com.disney.wdpro.facilityui.n2.permission_location_message_denied_permanently))));
        return rVar;
    }

    default PinBubbleCTAFacilityConfig getPinBubbleCTA(ro.x xVar, boolean z, com.disney.wdpro.facilityui.event.i iVar) {
        return null;
    }

    s3 getWayfindingFacilityConfig();

    default boolean isFastPassReturnTimesBlockEnabled() {
        return true;
    }

    default boolean isTipBoardSectionEnabled() {
        return true;
    }

    default PinBubbleCTAFacilityConfig getPinBubbleCTA(ro.x xVar, boolean z, com.disney.wdpro.facilityui.event.i iVar, q3 q3Var) {
        return null;
    }
}
