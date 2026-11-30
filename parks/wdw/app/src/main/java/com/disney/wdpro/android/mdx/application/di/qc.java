package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionRecommenderMapProvider;
import com.disney.wdpro.ma.orion.ui.pam.fragments.OrionMapNavigator;

/* JADX INFO: loaded from: classes32.dex */
public final class qc implements jm0.e<OrionMapNavigator> {
    private final nc module;
    private final jm0.j<OrionRecommenderMapProvider> orionRecommenderMapProvider;

    private qc(nc ncVar, jm0.j<OrionRecommenderMapProvider> jVar) {
        this.module = ncVar;
        this.orionRecommenderMapProvider = jVar;
    }

    public static qc a(nc ncVar, jm0.j<OrionRecommenderMapProvider> jVar) {
        return new qc(ncVar, jVar);
    }

    public static OrionMapNavigator c(nc ncVar, OrionRecommenderMapProvider orionRecommenderMapProvider) {
        return (OrionMapNavigator) jm0.i.e(ncVar.d(orionRecommenderMapProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionMapNavigator get() {
        return c(this.module, (OrionRecommenderMapProvider) this.orionRecommenderMapProvider.get());
    }
}
