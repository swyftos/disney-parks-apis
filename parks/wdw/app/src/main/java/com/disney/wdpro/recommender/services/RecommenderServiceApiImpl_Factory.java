package com.disney.wdpro.recommender.services;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.recommender.services.settings.RecommenderSecretConfig;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class RecommenderServiceApiImpl_Factory implements e<RecommenderServiceApiImpl> {
    private final j<RecommenderEnvironment> environmentProvider;
    private final j<x> oAuthApiClientProvider;
    private final j<RecommenderSecretConfig> recommenderSecretConfigProvider;

    private RecommenderServiceApiImpl_Factory(j<x> jVar, j<RecommenderEnvironment> jVar2, j<RecommenderSecretConfig> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.recommenderSecretConfigProvider = jVar3;
    }

    public static RecommenderServiceApiImpl_Factory create(j<x> jVar, j<RecommenderEnvironment> jVar2, j<RecommenderSecretConfig> jVar3) {
        return new RecommenderServiceApiImpl_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderServiceApiImpl newInstance(x xVar, RecommenderEnvironment recommenderEnvironment, RecommenderSecretConfig recommenderSecretConfig) {
        return new RecommenderServiceApiImpl(xVar, recommenderEnvironment, recommenderSecretConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceApiImpl m2get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (RecommenderEnvironment) this.environmentProvider.get(), (RecommenderSecretConfig) this.recommenderSecretConfigProvider.get());
    }
}
