package com.disney.wdpro.recommender.ui.model.transformer;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import jm0.j;
import oo.m;
import oo.n;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryItemTransformer_MembersInjector<S, T> implements im0.b<ItineraryItemTransformer<S, T>> {
    private final j<m> facilityRepositoryProvider;
    private final j<n> facilityStatusRepositoryProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<x> timeProvider;

    private ItineraryItemTransformer_MembersInjector(j<m> jVar, j<n> jVar2, j<LinkedGuestUtils> jVar3, j<x> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.facilityStatusRepositoryProvider = jVar2;
        this.linkedGuestUtilsProvider = jVar3;
        this.timeProvider = jVar4;
    }

    public static <S, T> im0.b<ItineraryItemTransformer<S, T>> create(j<m> jVar, j<n> jVar2, j<LinkedGuestUtils> jVar3, j<x> jVar4) {
        return new ItineraryItemTransformer_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static <S, T> void injectFacilityRepository(ItineraryItemTransformer<S, T> itineraryItemTransformer, m mVar) {
        itineraryItemTransformer.facilityRepository = mVar;
    }

    public static <S, T> void injectFacilityStatusRepository(ItineraryItemTransformer<S, T> itineraryItemTransformer, n nVar) {
        itineraryItemTransformer.facilityStatusRepository = nVar;
    }

    public static <S, T> void injectLinkedGuestUtils(ItineraryItemTransformer<S, T> itineraryItemTransformer, LinkedGuestUtils linkedGuestUtils) {
        itineraryItemTransformer.linkedGuestUtils = linkedGuestUtils;
    }

    public static <S, T> void injectTime(ItineraryItemTransformer<S, T> itineraryItemTransformer, x xVar) {
        itineraryItemTransformer.time = xVar;
    }

    public void injectMembers(ItineraryItemTransformer<S, T> itineraryItemTransformer) {
        injectFacilityRepository(itineraryItemTransformer, (m) this.facilityRepositoryProvider.get());
        injectFacilityStatusRepository(itineraryItemTransformer, (n) this.facilityStatusRepositoryProvider.get());
        injectLinkedGuestUtils(itineraryItemTransformer, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectTime(itineraryItemTransformer, (x) this.timeProvider.get());
    }
}
