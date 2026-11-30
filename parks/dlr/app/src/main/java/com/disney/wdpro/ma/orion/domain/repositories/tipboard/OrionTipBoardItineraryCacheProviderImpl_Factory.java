package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataRepository;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionTipBoardItineraryCacheProviderImpl_Factory implements e<OrionTipBoardItineraryCacheProviderImpl> {
    private final j<MAItinerary> maItineraryProvider;
    private final j<MAPlanDataRepository> maPlansDataProvider;
    private final j<x> timeProvider;

    private OrionTipBoardItineraryCacheProviderImpl_Factory(j<MAItinerary> jVar, j<MAPlanDataRepository> jVar2, j<x> jVar3) {
        this.maItineraryProvider = jVar;
        this.maPlansDataProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static OrionTipBoardItineraryCacheProviderImpl_Factory create(j<MAItinerary> jVar, j<MAPlanDataRepository> jVar2, j<x> jVar3) {
        return new OrionTipBoardItineraryCacheProviderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionTipBoardItineraryCacheProviderImpl newInstance(MAItinerary mAItinerary, MAPlanDataRepository mAPlanDataRepository, x xVar) {
        return new OrionTipBoardItineraryCacheProviderImpl(mAItinerary, mAPlanDataRepository, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardItineraryCacheProviderImpl m99get() {
        return newInstance((MAItinerary) this.maItineraryProvider.get(), (MAPlanDataRepository) this.maPlansDataProvider.get(), (x) this.timeProvider.get());
    }
}
