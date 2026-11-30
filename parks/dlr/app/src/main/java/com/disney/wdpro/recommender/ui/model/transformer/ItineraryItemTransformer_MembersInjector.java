package com.disney.wdpro.recommender.ui.model.transformer;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import tk0.j;
import yn.l;
import yn.m;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryItemTransformer_MembersInjector<S, T> implements sk0.b<ItineraryItemTransformer<S, T>> {
    private final j<l> facilityRepositoryProvider;
    private final j<m> facilityStatusRepositoryProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<x> timeProvider;

    private ItineraryItemTransformer_MembersInjector(j<l> jVar, j<m> jVar2, j<LinkedGuestUtils> jVar3, j<x> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.facilityStatusRepositoryProvider = jVar2;
        this.linkedGuestUtilsProvider = jVar3;
        this.timeProvider = jVar4;
    }

    public static <S, T> sk0.b<ItineraryItemTransformer<S, T>> create(j<l> jVar, j<m> jVar2, j<LinkedGuestUtils> jVar3, j<x> jVar4) {
        return new ItineraryItemTransformer_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static <S, T> void injectFacilityRepository(ItineraryItemTransformer<S, T> itineraryItemTransformer, l lVar) {
        itineraryItemTransformer.facilityRepository = lVar;
    }

    public static <S, T> void injectFacilityStatusRepository(ItineraryItemTransformer<S, T> itineraryItemTransformer, m mVar) {
        itineraryItemTransformer.facilityStatusRepository = mVar;
    }

    public static <S, T> void injectLinkedGuestUtils(ItineraryItemTransformer<S, T> itineraryItemTransformer, LinkedGuestUtils linkedGuestUtils) {
        itineraryItemTransformer.linkedGuestUtils = linkedGuestUtils;
    }

    public static <S, T> void injectTime(ItineraryItemTransformer<S, T> itineraryItemTransformer, x xVar) {
        itineraryItemTransformer.time = xVar;
    }

    public void injectMembers(ItineraryItemTransformer<S, T> itineraryItemTransformer) {
        injectFacilityRepository(itineraryItemTransformer, (l) this.facilityRepositoryProvider.get());
        injectFacilityStatusRepository(itineraryItemTransformer, (m) this.facilityStatusRepositoryProvider.get());
        injectLinkedGuestUtils(itineraryItemTransformer, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectTime(itineraryItemTransformer, (x) this.timeProvider.get());
    }
}
