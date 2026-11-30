package com.disney.wdpro.park.map;

import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<RecommenderMapDetailsProvider> recommenderMapDetailsProvider;

    private j(tk0.j<RecommenderMapDetailsProvider> jVar) {
        this.recommenderMapDetailsProvider = jVar;
    }

    public static j a(tk0.j<RecommenderMapDetailsProvider> jVar) {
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
