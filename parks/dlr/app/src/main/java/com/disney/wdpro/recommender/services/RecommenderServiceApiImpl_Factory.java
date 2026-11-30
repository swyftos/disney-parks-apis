package com.disney.wdpro.recommender.services;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.recommender.services.settings.RecommenderSecretConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderServiceApiImpl_Factory implements e<RecommenderServiceApiImpl> {
    private final j<RecommenderEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<RecommenderSecretConfig> recommenderSecretConfigProvider;

    private RecommenderServiceApiImpl_Factory(j<y> jVar, j<RecommenderEnvironment> jVar2, j<RecommenderSecretConfig> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.recommenderSecretConfigProvider = jVar3;
    }

    public static RecommenderServiceApiImpl_Factory create(j<y> jVar, j<RecommenderEnvironment> jVar2, j<RecommenderSecretConfig> jVar3) {
        return new RecommenderServiceApiImpl_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderServiceApiImpl newInstance(y yVar, RecommenderEnvironment recommenderEnvironment, RecommenderSecretConfig recommenderSecretConfig) {
        return new RecommenderServiceApiImpl(yVar, recommenderEnvironment, recommenderSecretConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceApiImpl m2get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (RecommenderEnvironment) this.environmentProvider.get(), (RecommenderSecretConfig) this.recommenderSecretConfigProvider.get());
    }
}
