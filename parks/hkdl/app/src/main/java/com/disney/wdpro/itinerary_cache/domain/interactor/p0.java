package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class p0 implements dl0.e<o0> {
    private final dl0.j<ItineraryDatabase> databaseProvider;
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<Map<Class<? extends ItineraryItem>, a>> itemTransformerMapProvider;
    private final dl0.j<mw.u> itineraryCacheDaoProvider;

    private p0(dl0.j<ItineraryDatabase> jVar, dl0.j<mw.u> jVar2, dl0.j<mw.n> jVar3, dl0.j<Map<Class<? extends ItineraryItem>, a>> jVar4) {
        this.databaseProvider = jVar;
        this.itineraryCacheDaoProvider = jVar2;
        this.guestDaoProvider = jVar3;
        this.itemTransformerMapProvider = jVar4;
    }

    public static p0 a(dl0.j<ItineraryDatabase> jVar, dl0.j<mw.u> jVar2, dl0.j<mw.n> jVar3, dl0.j<Map<Class<? extends ItineraryItem>, a>> jVar4) {
        return new p0(jVar, jVar2, jVar3, jVar4);
    }

    public static o0 c(ItineraryDatabase itineraryDatabase, mw.u uVar, mw.n nVar, Map<Class<? extends ItineraryItem>, a> map) {
        return new o0(itineraryDatabase, uVar, nVar, map);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o0 get() {
        return c((ItineraryDatabase) this.databaseProvider.get(), (mw.u) this.itineraryCacheDaoProvider.get(), (mw.n) this.guestDaoProvider.get(), (Map) this.itemTransformerMapProvider.get());
    }
}
