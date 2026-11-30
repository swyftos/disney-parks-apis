package com.disney.wdpro.recommender.ui.common.reporting;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderNewRelicReporterImpl_Factory implements e<RecommenderNewRelicReporterImpl> {
    private final j<o> crashHelperProvider;

    private RecommenderNewRelicReporterImpl_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static RecommenderNewRelicReporterImpl_Factory create(j<o> jVar) {
        return new RecommenderNewRelicReporterImpl_Factory(jVar);
    }

    public static RecommenderNewRelicReporterImpl newInstance(o oVar) {
        return new RecommenderNewRelicReporterImpl(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderNewRelicReporterImpl m22get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
