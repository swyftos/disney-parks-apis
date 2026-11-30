package com.disney.wdpro.recommender.core.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderMapDetailsProviderImpl_Factory implements tk0.e<RecommenderMapDetailsProviderImpl> {
    private final tk0.j<Context> contextProvider;

    private RecommenderMapDetailsProviderImpl_Factory(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static RecommenderMapDetailsProviderImpl_Factory create(tk0.j<Context> jVar) {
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
