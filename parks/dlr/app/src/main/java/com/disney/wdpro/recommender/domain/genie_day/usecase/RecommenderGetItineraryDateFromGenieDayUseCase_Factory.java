package com.disney.wdpro.recommender.domain.genie_day.usecase;

import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGetItineraryDateFromGenieDayUseCase_Factory implements e<RecommenderGetItineraryDateFromGenieDayUseCase> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private RecommenderGetItineraryDateFromGenieDayUseCase_Factory(j<DateTimeUtils> jVar) {
        this.dateTimeUtilsProvider = jVar;
    }

    public static RecommenderGetItineraryDateFromGenieDayUseCase_Factory create(j<DateTimeUtils> jVar) {
        return new RecommenderGetItineraryDateFromGenieDayUseCase_Factory(jVar);
    }

    public static RecommenderGetItineraryDateFromGenieDayUseCase newInstance(DateTimeUtils dateTimeUtils) {
        return new RecommenderGetItineraryDateFromGenieDayUseCase(dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGetItineraryDateFromGenieDayUseCase m281get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
