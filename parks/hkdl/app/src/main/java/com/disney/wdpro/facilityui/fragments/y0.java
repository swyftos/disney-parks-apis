package com.disney.wdpro.facilityui.fragments;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface y0 {
    default boolean a() {
        return true;
    }

    default PinBubbleCTAFacilityConfig b(au.x xVar, boolean z, ws.i iVar, q3 q3Var) {
        return null;
    }

    default PinBubbleCTAFacilityConfig f(au.x xVar, boolean z, ws.i iVar) {
        return null;
    }

    qt.g0 g();

    default q80.r i(Context context) {
        q80.r rVar = new q80.r();
        wo.f fVar = wo.f.LOCATION;
        rVar.b(fVar, new q80.p(context.getString(ls.n2.permission_location_title), context.getString(ls.n2.permission_location_message)));
        rVar.a(fVar, new q80.p((String) null, bp.m.a(context.getString(ls.n2.permission_location_message_denied_permanently))));
        return rVar;
    }

    default boolean o() {
        return true;
    }
}
