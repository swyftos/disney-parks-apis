package com.disney.wdpro.recommender.domain.park_hopping_hours.usecase;

import com.disney.wdpro.recommender.domain.park_hopping_hours.RecommenderParkHoppingHoursRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderParkHoppingHoursDataUseCaseImpl_Factory implements e<RecommenderParkHoppingHoursDataUseCaseImpl> {
    private final j<RecommenderParkHoppingHoursRepository> parkHoppingHoursRepositoryProvider;

    private RecommenderParkHoppingHoursDataUseCaseImpl_Factory(j<RecommenderParkHoppingHoursRepository> jVar) {
        this.parkHoppingHoursRepositoryProvider = jVar;
    }

    public static RecommenderParkHoppingHoursDataUseCaseImpl_Factory create(j<RecommenderParkHoppingHoursRepository> jVar) {
        return new RecommenderParkHoppingHoursDataUseCaseImpl_Factory(jVar);
    }

    public static RecommenderParkHoppingHoursDataUseCaseImpl newInstance(RecommenderParkHoppingHoursRepository recommenderParkHoppingHoursRepository) {
        return new RecommenderParkHoppingHoursDataUseCaseImpl(recommenderParkHoppingHoursRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderParkHoppingHoursDataUseCaseImpl m303get() {
        return newInstance((RecommenderParkHoppingHoursRepository) this.parkHoppingHoursRepositoryProvider.get());
    }
}
