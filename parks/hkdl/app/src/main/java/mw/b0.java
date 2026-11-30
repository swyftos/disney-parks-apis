package mw;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class b0 implements dl0.e<h> {
    private final dl0.j<ItineraryDatabase> databaseProvider;
    private final com.disney.wdpro.itinerary_cache.domain.interactor.x module;

    private b0(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        this.module = xVar;
        this.databaseProvider = jVar;
    }

    public static b0 a(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        return new b0(xVar, jVar);
    }

    public static h c(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, ItineraryDatabase itineraryDatabase) {
        return (h) dl0.i.e(xVar.e(itineraryDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
