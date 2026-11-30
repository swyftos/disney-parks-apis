package com.disney.wdpro.recommender.domain.home_banner.premier;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderHomePremierBannerRepositoryImpl_Factory implements e<RecommenderHomePremierBannerRepositoryImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<RecommenderHomePremierBannerServiceToDomainMapper> mapperProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<RecommenderPremierPassHomeBannerServiceToDomainMapper> premierPassMapperProvider;
    private final j<RecommenderGenieVASServiceApi> recommenderGenieVASServiceApiProvider;

    private RecommenderHomePremierBannerRepositoryImpl_Factory(j<RecommenderGenieVASServiceApi> jVar, j<RecommenderHomePremierBannerServiceToDomainMapper> jVar2, j<RecommenderPremierPassHomeBannerServiceToDomainMapper> jVar3, j<o> jVar4, j<MAParkAppConfiguration> jVar5, j<AuthenticationManager> jVar6) {
        this.recommenderGenieVASServiceApiProvider = jVar;
        this.mapperProvider = jVar2;
        this.premierPassMapperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
    }

    public static RecommenderHomePremierBannerRepositoryImpl_Factory create(j<RecommenderGenieVASServiceApi> jVar, j<RecommenderHomePremierBannerServiceToDomainMapper> jVar2, j<RecommenderPremierPassHomeBannerServiceToDomainMapper> jVar3, j<o> jVar4, j<MAParkAppConfiguration> jVar5, j<AuthenticationManager> jVar6) {
        return new RecommenderHomePremierBannerRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static RecommenderHomePremierBannerRepositoryImpl newInstance(RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, RecommenderHomePremierBannerServiceToDomainMapper recommenderHomePremierBannerServiceToDomainMapper, RecommenderPremierPassHomeBannerServiceToDomainMapper recommenderPremierPassHomeBannerServiceToDomainMapper, o oVar, MAParkAppConfiguration mAParkAppConfiguration, AuthenticationManager authenticationManager) {
        return new RecommenderHomePremierBannerRepositoryImpl(recommenderGenieVASServiceApi, recommenderHomePremierBannerServiceToDomainMapper, recommenderPremierPassHomeBannerServiceToDomainMapper, oVar, mAParkAppConfiguration, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderHomePremierBannerRepositoryImpl m288get() {
        return newInstance((RecommenderGenieVASServiceApi) this.recommenderGenieVASServiceApiProvider.get(), (RecommenderHomePremierBannerServiceToDomainMapper) this.mapperProvider.get(), (RecommenderPremierPassHomeBannerServiceToDomainMapper) this.premierPassMapperProvider.get(), (o) this.crashHelperProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
