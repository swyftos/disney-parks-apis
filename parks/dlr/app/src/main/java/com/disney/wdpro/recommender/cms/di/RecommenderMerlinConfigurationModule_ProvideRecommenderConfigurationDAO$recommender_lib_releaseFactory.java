package com.disney.wdpro.recommender.cms.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfigurationContent;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderRawConfiguration;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderMerlinConfigurationModule_ProvideRecommenderConfigurationDAO$recommender_lib_releaseFactory implements e<GenieRecommenderConfiguration> {
    private final j<w> databaseProvider;
    private final j<String> documentIdProvider;
    private final j<Gson> gsonProvider;
    private final j<ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent>> mapperProvider;
    private final RecommenderMerlinConfigurationModule module;

    private RecommenderMerlinConfigurationModule_ProvideRecommenderConfigurationDAO$recommender_lib_releaseFactory(RecommenderMerlinConfigurationModule recommenderMerlinConfigurationModule, j<w> jVar, j<Gson> jVar2, j<String> jVar3, j<ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent>> jVar4) {
        this.module = recommenderMerlinConfigurationModule;
        this.databaseProvider = jVar;
        this.gsonProvider = jVar2;
        this.documentIdProvider = jVar3;
        this.mapperProvider = jVar4;
    }

    public static RecommenderMerlinConfigurationModule_ProvideRecommenderConfigurationDAO$recommender_lib_releaseFactory create(RecommenderMerlinConfigurationModule recommenderMerlinConfigurationModule, j<w> jVar, j<Gson> jVar2, j<String> jVar3, j<ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent>> jVar4) {
        return new RecommenderMerlinConfigurationModule_ProvideRecommenderConfigurationDAO$recommender_lib_releaseFactory(recommenderMerlinConfigurationModule, jVar, jVar2, jVar3, jVar4);
    }

    public static GenieRecommenderConfiguration provideRecommenderConfigurationDAO$recommender_lib_release(RecommenderMerlinConfigurationModule recommenderMerlinConfigurationModule, w wVar, Gson gson, String str, ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent> modelMapper) {
        return (GenieRecommenderConfiguration) i.e(recommenderMerlinConfigurationModule.provideRecommenderConfigurationDAO$recommender_lib_release(wVar, gson, str, modelMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenieRecommenderConfiguration m5get() {
        return provideRecommenderConfigurationDAO$recommender_lib_release(this.module, (w) this.databaseProvider.get(), (Gson) this.gsonProvider.get(), (String) this.documentIdProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
