package mw;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class q0 implements dl0.e<z1> {
    private final dl0.j<ItineraryDatabase> databaseProvider;
    private final com.disney.wdpro.itinerary_cache.domain.interactor.x module;

    private q0(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        this.module = xVar;
        this.databaseProvider = jVar;
    }

    public static q0 a(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, dl0.j<ItineraryDatabase> jVar) {
        return new q0(xVar, jVar);
    }

    public static z1 c(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar, ItineraryDatabase itineraryDatabase) {
        return (z1) dl0.i.e(xVar.D(itineraryDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z1 get() {
        return c(this.module, (ItineraryDatabase) this.databaseProvider.get());
    }
}
