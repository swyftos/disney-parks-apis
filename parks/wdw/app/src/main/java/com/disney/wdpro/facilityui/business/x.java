package com.disney.wdpro.facilityui.business;

import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface x {
    CharSequence a(gp.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);

    CharSequence b(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);

    default CharSequence c(gp.x xVar) {
        return "";
    }

    boolean d(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);

    default CharSequence e(gp.x xVar) {
        return "";
    }

    default CharSequence f(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar) {
        return null;
    }

    CharSequence g(gp.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);
}
