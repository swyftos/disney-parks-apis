package com.disney.wdpro.recommender.cms.myday_banners;

import com.disney.wdpro.dash.couchbase.w;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPremierCommonContentDAO_Factory implements e<RecommenderPremierCommonContentDAO> {
    private final j<w> databaseProvider;
    private final j<Gson> gsonProvider;
    private final j<String> mobileMADocumentIdProvider;

    private RecommenderPremierCommonContentDAO_Factory(j<w> jVar, j<Gson> jVar2, j<String> jVar3) {
        this.databaseProvider = jVar;
        this.gsonProvider = jVar2;
        this.mobileMADocumentIdProvider = jVar3;
    }

    public static RecommenderPremierCommonContentDAO_Factory create(j<w> jVar, j<Gson> jVar2, j<String> jVar3) {
        return new RecommenderPremierCommonContentDAO_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderPremierCommonContentDAO newInstance(w wVar, Gson gson, String str) {
        return new RecommenderPremierCommonContentDAO(wVar, gson, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPremierCommonContentDAO m12get() {
        return newInstance((w) this.databaseProvider.get(), (Gson) this.gsonProvider.get(), (String) this.mobileMADocumentIdProvider.get());
    }
}
