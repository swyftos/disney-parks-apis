package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper_Factory implements e<RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper> {
    private final j<o> crashHelperProvider;
    private final j<x> timeProvider;

    private RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper_Factory(j<x> jVar, j<o> jVar2) {
        this.timeProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper_Factory create(j<x> jVar, j<o> jVar2) {
        return new RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper_Factory(jVar, jVar2);
    }

    public static RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper newInstance(x xVar, o oVar) {
        return new RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper(xVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper m268get() {
        return newInstance((x) this.timeProvider.get(), (o) this.crashHelperProvider.get());
    }
}
