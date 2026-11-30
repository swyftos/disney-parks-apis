package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
class n0<T extends ItineraryFacilityItem> extends a<T> {
    private final mw.l1 itineraryFacilityItemDao;

    n0(mw.n nVar, mw.l1 l1Var) {
        super(nVar);
        this.itineraryFacilityItemDao = l1Var;
    }

    void c(String str, T t, sw.g gVar) {
        sw.o oVar = new sw.o(new uw.f(this.encryptionHelper, t.getId()), new uw.f(this.encryptionHelper, t.getFacilityId()));
        oVar.l(t.getFacilityAvatarUrl());
        oVar.n(t.getLand());
        oVar.o(t.getLocation());
        oVar.m(t.getFacilityName());
        oVar.p(t.getResortArea());
        oVar.q(t.getResortCheckInTime());
        oVar.r(t.getResortCheckOutTime());
        oVar.k(t.getDineEvent());
        this.itineraryFacilityItemDao.a(oVar);
    }
}
