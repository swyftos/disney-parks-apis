package com.disney.wdpro.recommender.cms.di;

import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderCommonConfigurationModule_ProvideConfigurationDocumentId$recommender_cms_releaseFactory implements e<String> {
    private final j<String> channelIdProvider;
    private final RecommenderCommonConfigurationModule module;

    private RecommenderCommonConfigurationModule_ProvideConfigurationDocumentId$recommender_cms_releaseFactory(RecommenderCommonConfigurationModule recommenderCommonConfigurationModule, j<String> jVar) {
        this.module = recommenderCommonConfigurationModule;
        this.channelIdProvider = jVar;
    }

    public static RecommenderCommonConfigurationModule_ProvideConfigurationDocumentId$recommender_cms_releaseFactory create(RecommenderCommonConfigurationModule recommenderCommonConfigurationModule, j<String> jVar) {
        return new RecommenderCommonConfigurationModule_ProvideConfigurationDocumentId$recommender_cms_releaseFactory(recommenderCommonConfigurationModule, jVar);
    }

    public static String provideConfigurationDocumentId$recommender_cms_release(RecommenderCommonConfigurationModule recommenderCommonConfigurationModule, String str) {
        return (String) i.e(recommenderCommonConfigurationModule.provideConfigurationDocumentId$recommender_cms_release(str));
    }

    public String get() {
        return provideConfigurationDocumentId$recommender_cms_release(this.module, (String) this.channelIdProvider.get());
    }
}
