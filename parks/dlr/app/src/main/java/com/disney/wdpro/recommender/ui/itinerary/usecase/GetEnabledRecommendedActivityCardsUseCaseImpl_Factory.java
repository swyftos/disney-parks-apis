package com.disney.wdpro.recommender.ui.itinerary.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetEnabledRecommendedActivityCardsUseCaseImpl_Factory implements e<GetEnabledRecommendedActivityCardsUseCaseImpl> {
    private final j<o> crashHelperProvider;
    private final j<GenieRecommenderConfiguration> recommenderConfigurationProvider;

    private GetEnabledRecommendedActivityCardsUseCaseImpl_Factory(j<GenieRecommenderConfiguration> jVar, j<o> jVar2) {
        this.recommenderConfigurationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static GetEnabledRecommendedActivityCardsUseCaseImpl_Factory create(j<GenieRecommenderConfiguration> jVar, j<o> jVar2) {
        return new GetEnabledRecommendedActivityCardsUseCaseImpl_Factory(jVar, jVar2);
    }

    public static GetEnabledRecommendedActivityCardsUseCaseImpl newInstance(GenieRecommenderConfiguration genieRecommenderConfiguration, o oVar) {
        return new GetEnabledRecommendedActivityCardsUseCaseImpl(genieRecommenderConfiguration, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetEnabledRecommendedActivityCardsUseCaseImpl m75get() {
        return newInstance((GenieRecommenderConfiguration) this.recommenderConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
