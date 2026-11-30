package com.disney.wdpro.recommender.cms.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfigurationContent;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfigurationContentMapper;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderRawConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderCommonConfigurationModule_ProvideConfigurationContentMapper$recommender_cms_releaseFactory implements e<ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent>> {
    private final j<GenieRecommenderConfigurationContentMapper> mapperProvider;
    private final RecommenderCommonConfigurationModule module;

    private RecommenderCommonConfigurationModule_ProvideConfigurationContentMapper$recommender_cms_releaseFactory(RecommenderCommonConfigurationModule recommenderCommonConfigurationModule, j<GenieRecommenderConfigurationContentMapper> jVar) {
        this.module = recommenderCommonConfigurationModule;
        this.mapperProvider = jVar;
    }

    public static RecommenderCommonConfigurationModule_ProvideConfigurationContentMapper$recommender_cms_releaseFactory create(RecommenderCommonConfigurationModule recommenderCommonConfigurationModule, j<GenieRecommenderConfigurationContentMapper> jVar) {
        return new RecommenderCommonConfigurationModule_ProvideConfigurationContentMapper$recommender_cms_releaseFactory(recommenderCommonConfigurationModule, jVar);
    }

    public static ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent> provideConfigurationContentMapper$recommender_cms_release(RecommenderCommonConfigurationModule recommenderCommonConfigurationModule, GenieRecommenderConfigurationContentMapper genieRecommenderConfigurationContentMapper) {
        return (ModelMapper) i.e(recommenderCommonConfigurationModule.provideConfigurationContentMapper$recommender_cms_release(genieRecommenderConfigurationContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent> m3get() {
        return provideConfigurationContentMapper$recommender_cms_release(this.module, (GenieRecommenderConfigurationContentMapper) this.mapperProvider.get());
    }
}
