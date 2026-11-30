package com.disney.wdpro.reservations_linking_ui.model.mapper;

import com.disney.wdpro.facility.model.Facility;
import com.google.common.base.l;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import oo.m;

/* JADX INFO: loaded from: classes26.dex */
@Singleton
public class i {
    private final m facilityRepository;
    private final e partyMixMapper;
    private final g resortGuestsMapper;

    @Inject
    public i(m mVar, g gVar, e eVar) {
        this.resortGuestsMapper = gVar;
        this.partyMixMapper = eVar;
        this.facilityRepository = mVar;
    }

    public com.disney.wdpro.reservations_linking_ui.model.i a(x60.d dVar) {
        Map<String, x60.c> map;
        x60.c cVar;
        com.disney.wdpro.reservations_linking_ui.model.i iVar = new com.disney.wdpro.reservations_linking_ui.model.i();
        if (dVar != null) {
            iVar.f(dVar.reservationNumber);
            iVar.o(dVar.arrivalDateTime);
            iVar.r(dVar.departureDateTime);
            iVar.q(dVar.contactName);
            if (dVar.a() != null) {
                x60.d.c cVarA = dVar.a();
                iVar.p(l.k(m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF).l().g(cVarA.a(), cVarA.b(), new Object[0]));
            }
            List<x60.d.b> list = dVar.externalReferenceList;
            if (list != null && !list.isEmpty()) {
                iVar.s(dVar.externalReferenceList.get(0).number);
            }
            ArrayList arrayListI = q1.i();
            List<x60.d.a> list2 = dVar.accommodations;
            if (list2 != null && !list2.isEmpty()) {
                for (x60.d.a aVar : dVar.accommodations) {
                    com.disney.wdpro.reservations_linking_ui.model.h hVar = new com.disney.wdpro.reservations_linking_ui.model.h();
                    x60.d.f fVar = aVar.room;
                    if (fVar != null) {
                        hVar.n(fVar.typeCode);
                        hVar.m(aVar.room.description);
                    }
                    List<x60.b> list3 = aVar.transactionalGuestList;
                    if (list3 != null) {
                        hVar.j(this.resortGuestsMapper.a(list3));
                    }
                    Map<String, Integer> map2 = aVar.partyMix;
                    if (map2 != null) {
                        hVar.l(this.partyMixMapper.a(map2));
                    }
                    x60.d.g gVar = aVar.wdproResort;
                    if (gVar != null && (map = gVar.links) != null && map.containsKey("self") && (cVar = aVar.wdproResort.links.get("self")) != null) {
                        String strJ = com.disney.wdpro.reservations_linking_ui.util.f.j(cVar.a(), Facility.FacilityDataType.HOTELS);
                        hVar.d(strJ);
                        Facility facilityFindWithId = this.facilityRepository.findWithId(strJ);
                        if (facilityFindWithId != null) {
                            hVar.e(facilityFindWithId.getName());
                        }
                    }
                    x60.d.C0025d c0025d = aVar.packageEntitlement;
                    if (c0025d != null && !y.b(c0025d.code)) {
                        hVar.k(c0025d.code);
                    }
                    arrayListI.add(hVar);
                }
            }
            iVar.n(arrayListI);
        }
        return iVar;
    }
}
