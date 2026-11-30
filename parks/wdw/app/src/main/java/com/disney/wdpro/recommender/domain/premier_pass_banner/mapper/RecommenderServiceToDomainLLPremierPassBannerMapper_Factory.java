package com.disney.wdpro.recommender.domain.premier_pass_banner.mapper;

import com.disney.wdpro.commons.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderServiceToDomainLLPremierPassBannerMapper_Factory implements e<RecommenderServiceToDomainLLPremierPassBannerMapper> {
    private final j<x> timeProvider;

    private RecommenderServiceToDomainLLPremierPassBannerMapper_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static RecommenderServiceToDomainLLPremierPassBannerMapper_Factory create(j<x> jVar) {
        return new RecommenderServiceToDomainLLPremierPassBannerMapper_Factory(jVar);
    }

    public static RecommenderServiceToDomainLLPremierPassBannerMapper newInstance(x xVar) {
        return new RecommenderServiceToDomainLLPremierPassBannerMapper(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceToDomainLLPremierPassBannerMapper m305get() {
        return newInstance((x) this.timeProvider.get());
    }
}
