package com.disney.wdpro.recommender.domain.home_banner;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGetPostPurchasePremierPassDocIDUseCase_Factory implements e<RecommenderGetPostPurchasePremierPassDocIDUseCase> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<x> timeProvider;

    private RecommenderGetPostPurchasePremierPassDocIDUseCase_Factory(j<DateTimeUtils> jVar, j<x> jVar2, j<MAParkAppConfiguration> jVar3) {
        this.dateTimeUtilsProvider = jVar;
        this.timeProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static RecommenderGetPostPurchasePremierPassDocIDUseCase_Factory create(j<DateTimeUtils> jVar, j<x> jVar2, j<MAParkAppConfiguration> jVar3) {
        return new RecommenderGetPostPurchasePremierPassDocIDUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderGetPostPurchasePremierPassDocIDUseCase newInstance(DateTimeUtils dateTimeUtils, x xVar, MAParkAppConfiguration mAParkAppConfiguration) {
        return new RecommenderGetPostPurchasePremierPassDocIDUseCase(dateTimeUtils, xVar, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGetPostPurchasePremierPassDocIDUseCase m285get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (x) this.timeProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
