package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisher;
import com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisherImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderTempPublisherModule_ProvideTempItineraryResponsePublisher$recommender_lib_releaseFactory implements e<RecommenderTempItineraryResponsePublisher> {
    private final RecommenderTempPublisherModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<RecommenderTempItineraryResponsePublisherImpl> responsePublisherProvider;

    private RecommenderTempPublisherModule_ProvideTempItineraryResponsePublisher$recommender_lib_releaseFactory(RecommenderTempPublisherModule recommenderTempPublisherModule, j<ProxyFactory> jVar, j<RecommenderTempItineraryResponsePublisherImpl> jVar2) {
        this.module = recommenderTempPublisherModule;
        this.proxyFactoryProvider = jVar;
        this.responsePublisherProvider = jVar2;
    }

    public static RecommenderTempPublisherModule_ProvideTempItineraryResponsePublisher$recommender_lib_releaseFactory create(RecommenderTempPublisherModule recommenderTempPublisherModule, j<ProxyFactory> jVar, j<RecommenderTempItineraryResponsePublisherImpl> jVar2) {
        return new RecommenderTempPublisherModule_ProvideTempItineraryResponsePublisher$recommender_lib_releaseFactory(recommenderTempPublisherModule, jVar, jVar2);
    }

    public static RecommenderTempItineraryResponsePublisher provideTempItineraryResponsePublisher$recommender_lib_release(RecommenderTempPublisherModule recommenderTempPublisherModule, ProxyFactory proxyFactory, RecommenderTempItineraryResponsePublisherImpl recommenderTempItineraryResponsePublisherImpl) {
        return (RecommenderTempItineraryResponsePublisher) i.e(recommenderTempPublisherModule.provideTempItineraryResponsePublisher$recommender_lib_release(proxyFactory, recommenderTempItineraryResponsePublisherImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderTempItineraryResponsePublisher m123get() {
        return provideTempItineraryResponsePublisher$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RecommenderTempItineraryResponsePublisherImpl) this.responsePublisherProvider.get());
    }
}
