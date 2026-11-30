package com.disney.wdpro.facilityui.business;

import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface x {
    default CharSequence a(ro.x xVar) {
        return "";
    }

    default CharSequence b(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar) {
        return null;
    }

    CharSequence c(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);

    boolean d(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);

    CharSequence e(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);

    CharSequence f(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar);

    default CharSequence g(ro.x xVar) {
        return "";
    }
}
