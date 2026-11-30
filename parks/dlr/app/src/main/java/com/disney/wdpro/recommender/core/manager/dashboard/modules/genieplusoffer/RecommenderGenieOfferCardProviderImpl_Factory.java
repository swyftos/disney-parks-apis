package com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.repository.RecommenderGetHomeTileRepository;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieOfferCardProviderImpl_Factory implements e<RecommenderGenieOfferCardProviderImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<RecommenderGetHomeTileRepository> getHomeTileRepositoryProvider;
    private final j<RecommenderLocationRegionRepository> locationRegionRepositoryProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<SharedPreferences> sharedPreferencesV2Provider;
    private final j<x> timeProvider;
    private final j<OldOnboardingViewModel> viewModelProvider;

    private RecommenderGenieOfferCardProviderImpl_Factory(j<Context> jVar, j<RecommenderThemer> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<x> jVar4, j<OldOnboardingViewModel> jVar5, j<RecommenderLocationRegionRepository> jVar6, j<o> jVar7, j<RecommenderGetHomeTileRepository> jVar8, j<SharedPreferences> jVar9) {
        this.contextProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.timeProvider = jVar4;
        this.viewModelProvider = jVar5;
        this.locationRegionRepositoryProvider = jVar6;
        this.crashHelperProvider = jVar7;
        this.getHomeTileRepositoryProvider = jVar8;
        this.sharedPreferencesV2Provider = jVar9;
    }

    public static RecommenderGenieOfferCardProviderImpl_Factory create(j<Context> jVar, j<RecommenderThemer> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<x> jVar4, j<OldOnboardingViewModel> jVar5, j<RecommenderLocationRegionRepository> jVar6, j<o> jVar7, j<RecommenderGetHomeTileRepository> jVar8, j<SharedPreferences> jVar9) {
        return new RecommenderGenieOfferCardProviderImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static RecommenderGenieOfferCardProviderImpl newInstance(Context context, RecommenderThemer recommenderThemer, com.disney.wdpro.commons.utils.a aVar, x xVar, OldOnboardingViewModel oldOnboardingViewModel, RecommenderLocationRegionRepository recommenderLocationRegionRepository, o oVar, RecommenderGetHomeTileRepository recommenderGetHomeTileRepository) {
        return new RecommenderGenieOfferCardProviderImpl(context, recommenderThemer, aVar, xVar, oldOnboardingViewModel, recommenderLocationRegionRepository, oVar, recommenderGetHomeTileRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGenieOfferCardProviderImpl m142get() {
        RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImplNewInstance = newInstance((Context) this.contextProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (x) this.timeProvider.get(), (OldOnboardingViewModel) this.viewModelProvider.get(), (RecommenderLocationRegionRepository) this.locationRegionRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (RecommenderGetHomeTileRepository) this.getHomeTileRepositoryProvider.get());
        RecommenderGenieOfferCardProviderImpl_MembersInjector.injectSharedPreferencesV2(recommenderGenieOfferCardProviderImplNewInstance, (SharedPreferences) this.sharedPreferencesV2Provider.get());
        return recommenderGenieOfferCardProviderImplNewInstance;
    }
}
