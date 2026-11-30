package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.cms.commons.validation.RecommenderValidateReminderTypeUseCase;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderReminderCardModule_ProvidesValidateReminderTypeUseCaseFactory implements e<RecommenderValidateReminderTypeUseCase> {
    private final j<GenieRecommenderConfiguration> configProvider;
    private final j<o> crashHelperProvider;
    private final RecommenderReminderCardModule module;

    private RecommenderReminderCardModule_ProvidesValidateReminderTypeUseCaseFactory(RecommenderReminderCardModule recommenderReminderCardModule, j<GenieRecommenderConfiguration> jVar, j<o> jVar2) {
        this.module = recommenderReminderCardModule;
        this.configProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderReminderCardModule_ProvidesValidateReminderTypeUseCaseFactory create(RecommenderReminderCardModule recommenderReminderCardModule, j<GenieRecommenderConfiguration> jVar, j<o> jVar2) {
        return new RecommenderReminderCardModule_ProvidesValidateReminderTypeUseCaseFactory(recommenderReminderCardModule, jVar, jVar2);
    }

    public static RecommenderValidateReminderTypeUseCase providesValidateReminderTypeUseCase(RecommenderReminderCardModule recommenderReminderCardModule, GenieRecommenderConfiguration genieRecommenderConfiguration, o oVar) {
        return (RecommenderValidateReminderTypeUseCase) i.e(recommenderReminderCardModule.providesValidateReminderTypeUseCase(genieRecommenderConfiguration, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderValidateReminderTypeUseCase m122get() {
        return providesValidateReminderTypeUseCase(this.module, (GenieRecommenderConfiguration) this.configProvider.get(), (o) this.crashHelperProvider.get());
    }
}
