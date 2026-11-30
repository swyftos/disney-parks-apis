package mw;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class h0 implements dl0.e<ItineraryDatabase> {
    private final com.disney.wdpro.itinerary_cache.domain.interactor.x module;

    private h0(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar) {
        this.module = xVar;
    }

    public static h0 a(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar) {
        return new h0(xVar);
    }

    public static ItineraryDatabase c(com.disney.wdpro.itinerary_cache.domain.interactor.x xVar) {
        return (ItineraryDatabase) dl0.i.e(xVar.n());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ItineraryDatabase get() {
        return c(this.module);
    }
}
