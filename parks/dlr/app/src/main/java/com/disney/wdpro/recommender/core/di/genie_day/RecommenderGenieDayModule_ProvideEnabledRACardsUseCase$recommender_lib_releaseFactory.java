package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import com.disney.wdpro.recommender.ui.itinerary.usecase.GetEnabledRecommendedActivityCardsUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayModule_ProvideEnabledRACardsUseCase$recommender_lib_releaseFactory implements e<GetEnabledRecommendedActivityCardsUseCase> {
    private final j<GenieRecommenderConfiguration> configurationProvider;
    private final j<o> crashHelperProvider;
    private final RecommenderGenieDayModule module;

    private RecommenderGenieDayModule_ProvideEnabledRACardsUseCase$recommender_lib_releaseFactory(RecommenderGenieDayModule recommenderGenieDayModule, j<GenieRecommenderConfiguration> jVar, j<o> jVar2) {
        this.module = recommenderGenieDayModule;
        this.configurationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderGenieDayModule_ProvideEnabledRACardsUseCase$recommender_lib_releaseFactory create(RecommenderGenieDayModule recommenderGenieDayModule, j<GenieRecommenderConfiguration> jVar, j<o> jVar2) {
        return new RecommenderGenieDayModule_ProvideEnabledRACardsUseCase$recommender_lib_releaseFactory(recommenderGenieDayModule, jVar, jVar2);
    }

    public static GetEnabledRecommendedActivityCardsUseCase provideEnabledRACardsUseCase$recommender_lib_release(RecommenderGenieDayModule recommenderGenieDayModule, GenieRecommenderConfiguration genieRecommenderConfiguration, o oVar) {
        return (GetEnabledRecommendedActivityCardsUseCase) i.e(recommenderGenieDayModule.provideEnabledRACardsUseCase$recommender_lib_release(genieRecommenderConfiguration, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetEnabledRecommendedActivityCardsUseCase m115get() {
        return provideEnabledRACardsUseCase$recommender_lib_release(this.module, (GenieRecommenderConfiguration) this.configurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
