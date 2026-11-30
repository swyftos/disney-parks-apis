package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class SoftDeleteItineraryItemInteractorImpl_Factory implements jm0.e<SoftDeleteItineraryItemInteractorImpl> {
    private final jm0.j<ItineraryCacheDao> itineraryCacheDaoProvider;

    private SoftDeleteItineraryItemInteractorImpl_Factory(jm0.j<ItineraryCacheDao> jVar) {
        this.itineraryCacheDaoProvider = jVar;
    }

    public static SoftDeleteItineraryItemInteractorImpl_Factory create(jm0.j<ItineraryCacheDao> jVar) {
        return new SoftDeleteItineraryItemInteractorImpl_Factory(jVar);
    }

    public static SoftDeleteItineraryItemInteractorImpl newInstance(ItineraryCacheDao itineraryCacheDao) {
        return new SoftDeleteItineraryItemInteractorImpl(itineraryCacheDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SoftDeleteItineraryItemInteractorImpl m62get() {
        return newInstance((ItineraryCacheDao) this.itineraryCacheDaoProvider.get());
    }
}
