package com.disney.wdpro.recommender.ui.itinerary.reporting;

import com.disney.wdpro.recommender.ui.common.reporting.RecommenderNewRelicReporter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderItineraryNewRelicReporterImpl_Factory implements e<RecommenderItineraryNewRelicReporterImpl> {
    private final j<RecommenderNewRelicReporter> newRelicReporterProvider;

    private RecommenderItineraryNewRelicReporterImpl_Factory(j<RecommenderNewRelicReporter> jVar) {
        this.newRelicReporterProvider = jVar;
    }

    public static RecommenderItineraryNewRelicReporterImpl_Factory create(j<RecommenderNewRelicReporter> jVar) {
        return new RecommenderItineraryNewRelicReporterImpl_Factory(jVar);
    }

    public static RecommenderItineraryNewRelicReporterImpl newInstance(RecommenderNewRelicReporter recommenderNewRelicReporter) {
        return new RecommenderItineraryNewRelicReporterImpl(recommenderNewRelicReporter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderItineraryNewRelicReporterImpl m73get() {
        return newInstance((RecommenderNewRelicReporter) this.newRelicReporterProvider.get());
    }
}
