package mw;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class i0 implements dl0.e<f> {
    private final dl0.j<ItineraryDatabase> databaseProvider;
    private final com.disney.wdpro.itinerary_cache.domain.interactor.x module;

    private i0(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        this.module = xVar;
        this.databaseProvider = jVar;
    }

    public static i0 a(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        return new i0(xVar, jVar);
    }

    public static f c(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, ItineraryDatabase itineraryDatabase) {
        return (f) dl0.i.e(xVar.o(itineraryDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
