package com.disney.wdpro.recommender.ui.park_time;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.domain.park_hopping_hours.usecase.RecommenderParkHoppingHoursDataUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderParkTimeViewModel_Factory implements e<RecommenderParkTimeViewModel> {
    private final j<o> crashHelperProvider;
    private final j<RecommenderParkHoppingHoursDataUseCase> parkHoppingHoursDataUseCaseProvider;

    private RecommenderParkTimeViewModel_Factory(j<RecommenderParkHoppingHoursDataUseCase> jVar, j<o> jVar2) {
        this.parkHoppingHoursDataUseCaseProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderParkTimeViewModel_Factory create(j<RecommenderParkHoppingHoursDataUseCase> jVar, j<o> jVar2) {
        return new RecommenderParkTimeViewModel_Factory(jVar, jVar2);
    }

    public static RecommenderParkTimeViewModel newInstance(RecommenderParkHoppingHoursDataUseCase recommenderParkHoppingHoursDataUseCase, o oVar) {
        return new RecommenderParkTimeViewModel(recommenderParkHoppingHoursDataUseCase, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderParkTimeViewModel m87get() {
        return newInstance((RecommenderParkHoppingHoursDataUseCase) this.parkHoppingHoursDataUseCaseProvider.get(), (o) this.crashHelperProvider.get());
    }
}
