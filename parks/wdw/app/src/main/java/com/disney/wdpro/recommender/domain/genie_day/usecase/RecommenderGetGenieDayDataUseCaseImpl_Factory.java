package com.disney.wdpro.recommender.domain.genie_day.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDayRepository;
import com.disney.wdpro.recommender.domain.guest.RecommenderGuestAffiliationRepository;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderGetGenieDayDataUseCaseImpl_Factory implements e<RecommenderGetGenieDayDataUseCaseImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<RecommenderGenieDayRepository> genieDayRepositoryProvider;
    private final j<RecommenderGuestAffiliationRepository> guestAffiliationRepositoryProvider;
    private final j<RecommenderLocationRegionRepository> locationRegionRepositoryProvider;

    private RecommenderGetGenieDayDataUseCaseImpl_Factory(j<RecommenderGenieDayRepository> jVar, j<RecommenderGuestAffiliationRepository> jVar2, j<RecommenderLocationRegionRepository> jVar3, j<o> jVar4, j<AuthenticationManager> jVar5) {
        this.genieDayRepositoryProvider = jVar;
        this.guestAffiliationRepositoryProvider = jVar2;
        this.locationRegionRepositoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
    }

    public static RecommenderGetGenieDayDataUseCaseImpl_Factory create(j<RecommenderGenieDayRepository> jVar, j<RecommenderGuestAffiliationRepository> jVar2, j<RecommenderLocationRegionRepository> jVar3, j<o> jVar4, j<AuthenticationManager> jVar5) {
        return new RecommenderGetGenieDayDataUseCaseImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static RecommenderGetGenieDayDataUseCaseImpl newInstance(RecommenderGenieDayRepository recommenderGenieDayRepository, RecommenderGuestAffiliationRepository recommenderGuestAffiliationRepository, RecommenderLocationRegionRepository recommenderLocationRegionRepository, o oVar, AuthenticationManager authenticationManager) {
        return new RecommenderGetGenieDayDataUseCaseImpl(recommenderGenieDayRepository, recommenderGuestAffiliationRepository, recommenderLocationRegionRepository, oVar, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGetGenieDayDataUseCaseImpl m280get() {
        return newInstance((RecommenderGenieDayRepository) this.genieDayRepositoryProvider.get(), (RecommenderGuestAffiliationRepository) this.guestAffiliationRepositoryProvider.get(), (RecommenderLocationRegionRepository) this.locationRegionRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
