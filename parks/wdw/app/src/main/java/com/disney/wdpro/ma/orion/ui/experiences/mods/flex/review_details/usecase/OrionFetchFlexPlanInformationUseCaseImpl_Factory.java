package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase;

import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFetchFlexPlanInformationUseCaseImpl_Factory implements e<OrionFetchFlexPlanInformationUseCaseImpl> {
    private final j<MAItinerary> maItineraryProvider;

    private OrionFetchFlexPlanInformationUseCaseImpl_Factory(j<MAItinerary> jVar) {
        this.maItineraryProvider = jVar;
    }

    public static OrionFetchFlexPlanInformationUseCaseImpl_Factory create(j<MAItinerary> jVar) {
        return new OrionFetchFlexPlanInformationUseCaseImpl_Factory(jVar);
    }

    public static OrionFetchFlexPlanInformationUseCaseImpl newInstance(MAItinerary mAItinerary) {
        return new OrionFetchFlexPlanInformationUseCaseImpl(mAItinerary);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFetchFlexPlanInformationUseCaseImpl m394get() {
        return newInstance((MAItinerary) this.maItineraryProvider.get());
    }
}
