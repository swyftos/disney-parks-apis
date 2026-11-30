package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
public class o0 extends a<ItineraryItem> {
    private final ItineraryDatabase database;
    private final Map<Class<? extends ItineraryItem>, a> itemTransformerMap;
    private final mw.u itineraryCacheDao;

    @Inject
    o0(ItineraryDatabase itineraryDatabase, mw.u uVar, mw.n nVar, Map<Class<? extends ItineraryItem>, a> map) {
        super(nVar);
        this.itineraryCacheDao = uVar;
        this.database = itineraryDatabase;
        this.itemTransformerMap = map;
    }

    private void c(ItineraryItem itineraryItem, String str) {
        if (itineraryItem.getGuests() != null) {
            for (Guest guest : itineraryItem.getGuests()) {
                a(guest, str);
                sw.p pVar = new sw.p(new uw.f(this.encryptionHelper, guest.getXid()), new uw.f(this.encryptionHelper, itineraryItem.getId()));
                pVar.u(guest.isRedeemable());
                pVar.p(guest.getEntitlementId());
                pVar.q(guest.getItemId());
                pVar.t(guest.getOrderId());
                pVar.r(guest.getMepSerialNumber());
                pVar.n(guest.getBookingId());
                pVar.o(guest.isCancellable());
                pVar.s(guest.isModifiable());
                pVar.v(new uw.d(this.encryptionHelper, guest.getRedemptionsAllowed()));
                pVar.w(new uw.d(this.encryptionHelper, guest.getRedemptionsRemaining()));
                long jD = this.itineraryCacheDao.d(pVar);
                if (guest.getRoles() != null) {
                    Iterator it = guest.getRoles().iterator();
                    while (it.hasNext()) {
                        this.itineraryCacheDao.a(new sw.q(jD, new uw.f(this.encryptionHelper, (String) it.next())));
                    }
                }
            }
        }
    }

    private void d(ItineraryItem itineraryItem, sw.g gVar, String str) {
        sw.r rVar = new sw.r(new uw.f(this.encryptionHelper, itineraryItem.getId()), new uw.f(this.encryptionHelper, str));
        rVar.o(gVar);
        rVar.p(new Date());
        rVar.n(itineraryItem.getEndDateTime());
        rVar.u(itineraryItem.getStartDateTime());
        rVar.r(itineraryItem.isManageable());
        rVar.s(new uw.f(this.encryptionHelper, itineraryItem.getOwnerId()));
        rVar.v(itineraryItem.getType());
        rVar.q(itineraryItem.getLinkModels());
        rVar.t(itineraryItem.getPartyMix());
        if (itineraryItem instanceof DiningItem) {
            DiningItem diningItem = (DiningItem) itineraryItem;
            if (!com.google.common.base.v.b(diningItem.getDiningAsset())) {
                rVar.m(diningItem.getDiningAsset());
            }
        }
        this.itineraryCacheDao.b(rVar);
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    public void b(String str, ItineraryItem itineraryItem, sw.g gVar) {
        try {
            this.database.beginTransaction();
            d(itineraryItem, gVar, str);
            c(itineraryItem, str);
            a aVar = this.itemTransformerMap.get(itineraryItem.getClass());
            if (aVar != null) {
                aVar.b(str, itineraryItem, gVar);
            }
            this.database.setTransactionSuccessful();
        } finally {
            this.database.endTransaction();
        }
    }

    void e(String str, Collection<ItineraryItem> collection, sw.g gVar) {
        try {
            this.database.beginTransaction();
            if (collection != null) {
                Iterator<ItineraryItem> it = collection.iterator();
                while (it.hasNext()) {
                    b(str, it.next(), gVar);
                }
            }
            this.database.setTransactionSuccessful();
        } finally {
            this.database.endTransaction();
        }
    }
}
