package com.disney.wdpro.recommender.services.genie_vas;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.services.RecommenderEnvironment;
import com.disney.wdpro.recommender.services.settings.RecommenderSecretConfig;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class RecommenderGenieVASServiceApiImpl_Factory implements e<RecommenderGenieVASServiceApiImpl> {
    private final j<IDateTimeUtils> dateTimeUtilsProvider;
    private final j<RecommenderEnvironment> environmentProvider;
    private final j<MAHeaderProvider> headerProvider;
    private final j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final j<x> oAuthApiClientProvider;
    private final j<RecommenderSecretConfig> recommenderSecretConfigProvider;

    private RecommenderGenieVASServiceApiImpl_Factory(j<x> jVar, j<RecommenderEnvironment> jVar2, j<RecommenderSecretConfig> jVar3, j<IDateTimeUtils> jVar4, j<MAParkAppConfiguration> jVar5, j<MAHeaderProvider> jVar6) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.recommenderSecretConfigProvider = jVar3;
        this.dateTimeUtilsProvider = jVar4;
        this.maParkAppConfigurationProvider = jVar5;
        this.headerProvider = jVar6;
    }

    public static RecommenderGenieVASServiceApiImpl_Factory create(j<x> jVar, j<RecommenderEnvironment> jVar2, j<RecommenderSecretConfig> jVar3, j<IDateTimeUtils> jVar4, j<MAParkAppConfiguration> jVar5, j<MAHeaderProvider> jVar6) {
        return new RecommenderGenieVASServiceApiImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static RecommenderGenieVASServiceApiImpl newInstance(x xVar, RecommenderEnvironment recommenderEnvironment, RecommenderSecretConfig recommenderSecretConfig, IDateTimeUtils iDateTimeUtils, MAParkAppConfiguration mAParkAppConfiguration, MAHeaderProvider mAHeaderProvider) {
        return new RecommenderGenieVASServiceApiImpl(xVar, recommenderEnvironment, recommenderSecretConfig, iDateTimeUtils, mAParkAppConfiguration, mAHeaderProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGenieVASServiceApiImpl m5get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (RecommenderEnvironment) this.environmentProvider.get(), (RecommenderSecretConfig) this.recommenderSecretConfigProvider.get(), (IDateTimeUtils) this.dateTimeUtilsProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get(), (MAHeaderProvider) this.headerProvider.get());
    }
}
