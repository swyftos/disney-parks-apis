package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes;

import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPassesFilterProductsByDateUseCase_Factory implements e<RecommenderPassesFilterProductsByDateUseCase> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private RecommenderPassesFilterProductsByDateUseCase_Factory(j<DateTimeUtils> jVar) {
        this.dateTimeUtilsProvider = jVar;
    }

    public static RecommenderPassesFilterProductsByDateUseCase_Factory create(j<DateTimeUtils> jVar) {
        return new RecommenderPassesFilterProductsByDateUseCase_Factory(jVar);
    }

    public static RecommenderPassesFilterProductsByDateUseCase newInstance(DateTimeUtils dateTimeUtils) {
        return new RecommenderPassesFilterProductsByDateUseCase(dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPassesFilterProductsByDateUseCase m143get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
