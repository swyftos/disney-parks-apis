package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Iterator;
import javax.inject.Inject;
import javax.inject.Singleton;
import mw.z1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class j1 extends a<ResortItem> {
    private final ItineraryDatabase database;
    private final z1 resortItemDao;

    @Inject
    j1(ItineraryDatabase itineraryDatabase, mw.n nVar, z1 z1Var) {
        super(nVar);
        this.database = itineraryDatabase;
        this.resortItemDao = z1Var;
    }

    private void c(ResortItem resortItem, String str) {
        if (resortItem.getAccommodations() != null) {
            for (Accommodation accommodation : resortItem.getAccommodations()) {
                sw.a aVar = new sw.a(new uw.f(this.encryptionHelper, accommodation.getId()), new uw.f(this.encryptionHelper, resortItem.getId()));
                aVar.s(accommodation.getName());
                aVar.z(accommodation.getStatus());
                aVar.w(accommodation.getResortCheckInTime());
                aVar.x(accommodation.getResortCheckOutTime());
                aVar.o(accommodation.getArrivalDateTime());
                aVar.q(accommodation.getDepartureDateTime());
                aVar.r(new uw.f(this.encryptionHelper, accommodation.getFacilityId()));
                aVar.v(accommodation.getResortArea());
                aVar.y(new uw.e(this.encryptionHelper, accommodation.getRoom()));
                aVar.u(accommodation.getPartyMix());
                aVar.t(accommodation.getPackageEntitlement());
                aVar.p(new uw.f(this.encryptionHelper, accommodation.getCode() != null ? accommodation.getCode() : C4Constants.LogDomain.DEFAULT));
                this.resortItemDao.d(aVar);
                d(accommodation, str);
            }
        }
    }

    private void d(Accommodation accommodation, String str) {
        if (accommodation.getGuests() != null) {
            for (Guest guest : accommodation.getGuests()) {
                a(guest, str);
                long jC = this.resortItemDao.c(new sw.b(new uw.f(this.encryptionHelper, accommodation.getId()), new uw.f(this.encryptionHelper, guest.getXid())));
                if (guest.getRoles() != null) {
                    Iterator it = guest.getRoles().iterator();
                    while (it.hasNext()) {
                        this.resortItemDao.a(new sw.c(jC, (String) it.next()));
                    }
                }
            }
        }
    }

    private void e(ResortItem resortItem) {
        sw.z zVar = new sw.z(new uw.f(this.encryptionHelper, resortItem.getId()));
        zVar.h(new uw.f(this.encryptionHelper, resortItem.getConfirmationNumber()));
        zVar.j(new uw.f(this.encryptionHelper, resortItem.getReservationNumber()));
        zVar.l(new uw.f(this.encryptionHelper, resortItem.getTravelPlanId()));
        zVar.k(resortItem.getStatus());
        zVar.i(resortItem.getOlciEligibility());
        zVar.m(resortItem.getWaterparkAccessEligible());
        this.resortItemDao.b(zVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void b(String str, ResortItem resortItem, sw.g gVar) {
        try {
            this.database.beginTransaction();
            e(resortItem);
            c(resortItem, str);
            this.database.setTransactionSuccessful();
        } finally {
            this.database.endTransaction();
        }
    }
}
