package com.disney.wdpro.recommender.ui.itinerary.factory;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.cms.commons.validation.RecommenderValidateReminderTypeUseCase;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderMyDayReminderStateFactory_Factory implements e<RecommenderMyDayReminderStateFactory> {
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<IDateTimeUtils> dateTimeUtilsProvider;
    private final j<RecommenderValidateReminderTypeUseCase> validateReminderTypeUseCaseProvider;

    private RecommenderMyDayReminderStateFactory_Factory(j<IDateTimeUtils> jVar, j<RecommenderValidateReminderTypeUseCase> jVar2, j<o> jVar3, j<Context> jVar4) {
        this.dateTimeUtilsProvider = jVar;
        this.validateReminderTypeUseCaseProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static RecommenderMyDayReminderStateFactory_Factory create(j<IDateTimeUtils> jVar, j<RecommenderValidateReminderTypeUseCase> jVar2, j<o> jVar3, j<Context> jVar4) {
        return new RecommenderMyDayReminderStateFactory_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderMyDayReminderStateFactory newInstance(IDateTimeUtils iDateTimeUtils, RecommenderValidateReminderTypeUseCase recommenderValidateReminderTypeUseCase, o oVar, Context context) {
        return new RecommenderMyDayReminderStateFactory(iDateTimeUtils, recommenderValidateReminderTypeUseCase, oVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMyDayReminderStateFactory m60get() {
        return newInstance((IDateTimeUtils) this.dateTimeUtilsProvider.get(), (RecommenderValidateReminderTypeUseCase) this.validateReminderTypeUseCaseProvider.get(), (o) this.crashHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
