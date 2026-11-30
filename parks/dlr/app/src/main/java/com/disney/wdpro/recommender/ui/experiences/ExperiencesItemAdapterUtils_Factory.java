package com.disney.wdpro.recommender.ui.experiences;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ExperiencesItemAdapterUtils_Factory implements e<ExperiencesItemAdapterUtils> {
    private final j<RecommenderThemer> recommenderThemerProvider;

    private ExperiencesItemAdapterUtils_Factory(j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static ExperiencesItemAdapterUtils_Factory create(j<RecommenderThemer> jVar) {
        return new ExperiencesItemAdapterUtils_Factory(jVar);
    }

    public static ExperiencesItemAdapterUtils newInstance(RecommenderThemer recommenderThemer) {
        return new ExperiencesItemAdapterUtils(recommenderThemer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExperiencesItemAdapterUtils m30get() {
        return newInstance((RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
