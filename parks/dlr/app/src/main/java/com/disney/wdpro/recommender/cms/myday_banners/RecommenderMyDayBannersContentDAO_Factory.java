package com.disney.wdpro.recommender.cms.myday_banners;

import com.disney.wdpro.dash.couchbase.w;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderMyDayBannersContentDAO_Factory implements e<RecommenderMyDayBannersContentDAO> {
    private final j<w> databaseProvider;
    private final j<Gson> gsonProvider;
    private final j<String> merlinContentIdProvider;

    private RecommenderMyDayBannersContentDAO_Factory(j<w> jVar, j<Gson> jVar2, j<String> jVar3) {
        this.databaseProvider = jVar;
        this.gsonProvider = jVar2;
        this.merlinContentIdProvider = jVar3;
    }

    public static RecommenderMyDayBannersContentDAO_Factory create(j<w> jVar, j<Gson> jVar2, j<String> jVar3) {
        return new RecommenderMyDayBannersContentDAO_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderMyDayBannersContentDAO newInstance(w wVar, Gson gson, String str) {
        return new RecommenderMyDayBannersContentDAO(wVar, gson, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMyDayBannersContentDAO m8get() {
        return newInstance((w) this.databaseProvider.get(), (Gson) this.gsonProvider.get(), (String) this.merlinContentIdProvider.get());
    }
}
