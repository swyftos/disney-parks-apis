package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class g extends a<DlrResortItem> {
    private final ItineraryDatabase database;
    private final mw.c resortItemDao;

    @Inject
    g(ItineraryDatabase itineraryDatabase, mw.n nVar, mw.c cVar) {
        super(nVar);
        this.database = itineraryDatabase;
        this.resortItemDao = cVar;
    }

    private void d(DlrResortItem dlrResortItem) {
        if (dlrResortItem.getAccommodations() != null) {
            for (DlrAccommodation dlrAccommodation : dlrResortItem.getAccommodations()) {
                sw.e eVar = new sw.e(new uw.f(this.encryptionHelper, dlrAccommodation.getId()), new uw.f(this.encryptionHelper, dlrResortItem.getId()));
                eVar.p(dlrAccommodation.getName());
                eVar.s(dlrAccommodation.getStatus());
                eVar.l(dlrAccommodation.getArrivalDateTime());
                eVar.n(dlrAccommodation.getDepartureDateTime());
                eVar.o(new uw.f(this.encryptionHelper, dlrAccommodation.getFacilityId()));
                eVar.q(dlrAccommodation.getResortArea());
                eVar.r(new uw.c(this.encryptionHelper, dlrAccommodation.getRoom()));
                eVar.t(dlrAccommodation.getStayLength());
                eVar.m(new uw.f(this.encryptionHelper, dlrAccommodation.getCode() != null ? dlrAccommodation.getCode() : C4Constants.LogDomain.DEFAULT));
                this.resortItemDao.a(eVar);
            }
        }
    }

    private void e(DlrResortItem dlrResortItem) {
        sw.f fVar = new sw.f(new uw.f(this.encryptionHelper, dlrResortItem.getId()));
        fVar.f(new uw.f(this.encryptionHelper, dlrResortItem.getConfirmationNumber()));
        fVar.g(dlrResortItem.hasExternalConfirmationNumber());
        fVar.i(new uw.f(this.encryptionHelper, dlrResortItem.getReservationNumber()));
        fVar.h(dlrResortItem.getOlciEligibility());
        this.resortItemDao.b(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(DlrResortItem dlrResortItem) {
        e(dlrResortItem);
        d(dlrResortItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void b(String str, final DlrResortItem dlrResortItem, sw.g gVar) {
        this.database.runInTransaction(new Runnable() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.f
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g(dlrResortItem);
            }
        });
    }
}
