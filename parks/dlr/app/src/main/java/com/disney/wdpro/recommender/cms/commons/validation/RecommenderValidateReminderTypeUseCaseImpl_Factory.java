package com.disney.wdpro.recommender.cms.commons.validation;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderValidateReminderTypeUseCaseImpl_Factory implements e<RecommenderValidateReminderTypeUseCaseImpl> {
    private final j<GenieRecommenderConfiguration> configProvider;
    private final j<o> crashHelperProvider;

    private RecommenderValidateReminderTypeUseCaseImpl_Factory(j<GenieRecommenderConfiguration> jVar, j<o> jVar2) {
        this.configProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderValidateReminderTypeUseCaseImpl_Factory create(j<GenieRecommenderConfiguration> jVar, j<o> jVar2) {
        return new RecommenderValidateReminderTypeUseCaseImpl_Factory(jVar, jVar2);
    }

    public static RecommenderValidateReminderTypeUseCaseImpl newInstance(GenieRecommenderConfiguration genieRecommenderConfiguration, o oVar) {
        return new RecommenderValidateReminderTypeUseCaseImpl(genieRecommenderConfiguration, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderValidateReminderTypeUseCaseImpl m0get() {
        return newInstance((GenieRecommenderConfiguration) this.configProvider.get(), (o) this.crashHelperProvider.get());
    }
}
