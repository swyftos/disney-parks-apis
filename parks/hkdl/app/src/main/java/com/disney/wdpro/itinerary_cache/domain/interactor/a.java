package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.GuestIdentifier;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
abstract class a<T extends ItineraryItem> {
    private final mw.n guestDao;
    protected final uw.a encryptionHelper = uw.a.b();
    protected final String NO_CODE_RESORT_HOTEL = C4Constants.LogDomain.DEFAULT;

    a(mw.n nVar) {
        this.guestDao = nVar;
    }

    void a(Guest guest, String str) {
        uw.f fVar = new uw.f(this.encryptionHelper, guest.getXid());
        sw.l lVar = new sw.l(fVar, str);
        lVar.z(new uw.f(this.encryptionHelper, guest.getFirstName()));
        lVar.G(new uw.f(this.encryptionHelper, guest.getLastName()));
        lVar.J(new uw.f(this.encryptionHelper, guest.getSwid()));
        lVar.F(new uw.f(this.encryptionHelper, guest.getGuid()));
        lVar.v(new uw.f(this.encryptionHelper, guest.getAgeGroup()));
        lVar.I(guest.getProfileHref());
        lVar.x(guest.getAvatarId());
        lVar.D(guest.getGuestId());
        lVar.C(guest.getGroupId());
        lVar.t(guest.getAccessClassification());
        lVar.A(guest.getGroupClassification());
        lVar.B(guest.getGroupClassificationDescription());
        lVar.u(guest.getAge());
        lVar.E(guest.getGuestType());
        lVar.w(guest.getAvatar());
        lVar.y(guest.getEmails());
        lVar.H(guest.getPhones());
        this.guestDao.b(lVar);
        if (guest.getGuestIdentifiers() != null) {
            for (GuestIdentifier guestIdentifier : guest.getGuestIdentifiers()) {
                this.guestDao.c(new sw.m(fVar, guestIdentifier.getValue(), guestIdentifier.getType()));
            }
        }
        if (guest.getRelationships() != null) {
            Iterator it = guest.getRelationships().iterator();
            while (it.hasNext()) {
                this.guestDao.a(new sw.n(fVar, (String) it.next()));
            }
        }
    }

    abstract void b(String str, T t, sw.g gVar);
}
