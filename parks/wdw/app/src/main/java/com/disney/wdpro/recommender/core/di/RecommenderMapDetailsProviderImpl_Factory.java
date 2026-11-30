package com.disney.wdpro.recommender.core.di;

import android.content.Context;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderMapDetailsProviderImpl_Factory implements jm0.e<RecommenderMapDetailsProviderImpl> {
    private final jm0.j<Context> contextProvider;

    private RecommenderMapDetailsProviderImpl_Factory(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static RecommenderMapDetailsProviderImpl_Factory create(jm0.j<Context> jVar) {
        return new RecommenderMapDetailsProviderImpl_Factory(jVar);
    }

    public static RecommenderMapDetailsProviderImpl newInstance(Context context) {
        return new RecommenderMapDetailsProviderImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMapDetailsProviderImpl m78get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
