package com.disney.wdpro.recommender.core.viewmodels;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderSubMenuSharedViewModel_Factory implements e<RecommenderSubMenuSharedViewModel> {
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private RecommenderSubMenuSharedViewModel_Factory(j<DateTimeUtils> jVar, j<o> jVar2) {
        this.dateTimeUtilsProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderSubMenuSharedViewModel_Factory create(j<DateTimeUtils> jVar, j<o> jVar2) {
        return new RecommenderSubMenuSharedViewModel_Factory(jVar, jVar2);
    }

    public static RecommenderSubMenuSharedViewModel newInstance(DateTimeUtils dateTimeUtils, o oVar) {
        return new RecommenderSubMenuSharedViewModel(dateTimeUtils, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderSubMenuSharedViewModel m159get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (o) this.crashHelperProvider.get());
    }
}
