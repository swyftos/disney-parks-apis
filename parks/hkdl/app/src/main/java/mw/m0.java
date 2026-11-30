package mw;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class m0 implements dl0.e<r1> {
    private final dl0.j<ItineraryDatabase> databaseProvider;
    private final com.disney.wdpro.itinerary_cache.domain.interactor.x module;

    private m0(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        this.module = xVar;
        this.databaseProvider = jVar;
    }

    public static m0 a(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        return new m0(xVar, jVar);
    }

    public static r1 c(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, ItineraryDatabase itineraryDatabase) {
        return (r1) dl0.i.e(xVar.v(itineraryDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
