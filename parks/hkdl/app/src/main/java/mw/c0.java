package mw;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class c0 implements dl0.e<j> {
    private final dl0.j<ItineraryDatabase> databaseProvider;
    private final com.disney.wdpro.itinerary_cache.domain.interactor.x module;

    private c0(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        this.module = xVar;
        this.databaseProvider = jVar;
    }

    public static c0 a(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        return new c0(xVar, jVar);
    }

    public static j c(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, ItineraryDatabase itineraryDatabase) {
        return (j) dl0.i.e(xVar.g(itineraryDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
