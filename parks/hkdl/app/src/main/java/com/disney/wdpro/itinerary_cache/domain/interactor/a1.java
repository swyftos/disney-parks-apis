package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import javax.inject.Inject;
import javax.inject.Singleton;
import mw.t1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
class a1 extends a<PersonalScheduleItem> {
    private final t1 personalScheduleItemDao;

    @Inject
    a1(mw.n nVar, t1 t1Var) {
        super(nVar);
        this.personalScheduleItemDao = t1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(String str, PersonalScheduleItem personalScheduleItem, sw.g gVar) {
        sw.w wVar = new sw.w(new uw.f(this.encryptionHelper, personalScheduleItem.getId()));
        wVar.f(personalScheduleItem.getEntitlementName());
        wVar.g(personalScheduleItem.getFacilityName());
        wVar.e(personalScheduleItem.getDescription());
        this.personalScheduleItemDao.a(wVar);
    }
}
