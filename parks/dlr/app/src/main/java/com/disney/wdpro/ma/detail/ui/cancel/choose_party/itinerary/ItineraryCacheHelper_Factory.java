package com.disney.wdpro.ma.detail.ui.cancel.choose_party.itinerary;

import com.disney.wdpro.itinerary_cache.domain.interactor.InsertItineraryItemsInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.SoftDeleteItineraryItemInteractor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class ItineraryCacheHelper_Factory implements e<ItineraryCacheHelper> {
    private final j<InsertItineraryItemsInteractor> insertItineraryItemsInteractorProvider;
    private final j<SoftDeleteItineraryItemInteractor> softDeleteItineraryItemInteractorProvider;

    private ItineraryCacheHelper_Factory(j<SoftDeleteItineraryItemInteractor> jVar, j<InsertItineraryItemsInteractor> jVar2) {
        this.softDeleteItineraryItemInteractorProvider = jVar;
        this.insertItineraryItemsInteractorProvider = jVar2;
    }

    public static ItineraryCacheHelper_Factory create(j<SoftDeleteItineraryItemInteractor> jVar, j<InsertItineraryItemsInteractor> jVar2) {
        return new ItineraryCacheHelper_Factory(jVar, jVar2);
    }

    public static ItineraryCacheHelper newInstance(SoftDeleteItineraryItemInteractor softDeleteItineraryItemInteractor, InsertItineraryItemsInteractor insertItineraryItemsInteractor) {
        return new ItineraryCacheHelper(softDeleteItineraryItemInteractor, insertItineraryItemsInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryCacheHelper m47get() {
        return newInstance((SoftDeleteItineraryItemInteractor) this.softDeleteItineraryItemInteractorProvider.get(), (InsertItineraryItemsInteractor) this.insertItineraryItemsInteractorProvider.get());
    }
}
