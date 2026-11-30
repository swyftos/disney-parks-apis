package com.disney.wdpro.park.map;

import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider;

/* JADX INFO: loaded from: classes22.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<RecommenderMapDetailsProvider> recommenderMapDetailsProvider;

    private j(jm0.j<RecommenderMapDetailsProvider> jVar) {
        this.recommenderMapDetailsProvider = jVar;
    }

    public static j a(jm0.j<RecommenderMapDetailsProvider> jVar) {
        return new j(jVar);
    }

    public static i c(RecommenderMapDetailsProvider recommenderMapDetailsProvider) {
        return new i(recommenderMapDetailsProvider);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((RecommenderMapDetailsProvider) this.recommenderMapDetailsProvider.get());
    }
}
