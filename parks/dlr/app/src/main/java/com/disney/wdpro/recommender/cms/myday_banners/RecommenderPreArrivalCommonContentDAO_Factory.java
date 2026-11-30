package com.disney.wdpro.recommender.cms.myday_banners;

import com.disney.wdpro.dash.couchbase.w;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPreArrivalCommonContentDAO_Factory implements e<RecommenderPreArrivalCommonContentDAO> {
    private final j<w> databaseProvider;
    private final j<Gson> gsonProvider;
    private final j<String> mobileMADocumentIdProvider;

    private RecommenderPreArrivalCommonContentDAO_Factory(j<w> jVar, j<Gson> jVar2, j<String> jVar3) {
        this.databaseProvider = jVar;
        this.gsonProvider = jVar2;
        this.mobileMADocumentIdProvider = jVar3;
    }

    public static RecommenderPreArrivalCommonContentDAO_Factory create(j<w> jVar, j<Gson> jVar2, j<String> jVar3) {
        return new RecommenderPreArrivalCommonContentDAO_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderPreArrivalCommonContentDAO newInstance(w wVar, Gson gson, String str) {
        return new RecommenderPreArrivalCommonContentDAO(wVar, gson, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPreArrivalCommonContentDAO m10get() {
        return newInstance((w) this.databaseProvider.get(), (Gson) this.gsonProvider.get(), (String) this.mobileMADocumentIdProvider.get());
    }
}
