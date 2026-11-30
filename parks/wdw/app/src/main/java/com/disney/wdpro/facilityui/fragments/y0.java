package com.disney.wdpro.facilityui.fragments;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public interface y0 {
    default boolean a() {
        return true;
    }

    default PinBubbleCTAFacilityConfig b(gp.x xVar, boolean z, com.disney.wdpro.facilityui.event.i iVar, s3 s3Var) {
        return null;
    }

    default PinBubbleCTAFacilityConfig c(gp.x xVar, boolean z, com.disney.wdpro.facilityui.event.i iVar) {
        return null;
    }

    com.disney.wdpro.facilityui.manager.n0 d();

    default com.disney.wdpro.support.permissions.r e(Context context) {
        com.disney.wdpro.support.permissions.r rVar = new com.disney.wdpro.support.permissions.r();
        cn.f fVar = cn.f.LOCATION;
        rVar.b(fVar, new com.disney.wdpro.support.permissions.p(context.getString(com.disney.wdpro.facilityui.o2.permission_location_title), context.getString(com.disney.wdpro.facilityui.o2.permission_location_message)));
        rVar.a(fVar, new com.disney.wdpro.support.permissions.p((String) null, com.disney.wdpro.commons.utils.m.a(context.getString(com.disney.wdpro.facilityui.o2.permission_location_message_denied_permanently))));
        return rVar;
    }

    u3 f();

    default boolean g() {
        return true;
    }
}
