package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: classes5.dex */
public final class DeleteItineraryItemsInteractorImpl_Factory implements jm0.e<DeleteItineraryItemsInteractorImpl> {
    private final jm0.j<ItineraryCacheDao> itineraryCacheDaoProvider;

    private DeleteItineraryItemsInteractorImpl_Factory(jm0.j<ItineraryCacheDao> jVar) {
        this.itineraryCacheDaoProvider = jVar;
    }

    public static DeleteItineraryItemsInteractorImpl_Factory create(jm0.j<ItineraryCacheDao> jVar) {
        return new DeleteItineraryItemsInteractorImpl_Factory(jVar);
    }

    public static DeleteItineraryItemsInteractorImpl newInstance(ItineraryCacheDao itineraryCacheDao) {
        return new DeleteItineraryItemsInteractorImpl(itineraryCacheDao);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeleteItineraryItemsInteractorImpl m2get() {
        return newInstance((ItineraryCacheDao) this.itineraryCacheDaoProvider.get());
    }
}
