package com.disney.wdpro.recommender.domain.genie_day;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.domain.genie_day.cache.RecommenderBuildItineraryCache;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderItineraryResponseToRecommenderGenieDayMapper;
import com.disney.wdpro.recommender.services.model.MalformedFlexItemsLogger;
import com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisher;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderAggregatorGenieDayRepository_Factory implements e<RecommenderAggregatorGenieDayRepository> {
    private final j<Integer> cacheTTLInSecondsProvider;
    private final j<o> crashHelperProvider;
    private final j<MalformedFlexItemsLogger> flexItemsLoggerProvider;
    private final j<RecommenderBuildItineraryCache> genieDayCacheProvider;
    private final j<CoroutineContext> ioContextProvider;
    private final j<CoroutineContext> mainContextProvider;
    private final j<ModelMapper<RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput, RecommenderGenieDay>> mapperProvider;
    private final j<RecommenderManager> recommenderManagerProvider;
    private final j<RecommenderTempItineraryResponsePublisher> responsePublisherProvider;

    private RecommenderAggregatorGenieDayRepository_Factory(j<RecommenderManager> jVar, j<RecommenderBuildItineraryCache> jVar2, j<ModelMapper<RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput, RecommenderGenieDay>> jVar3, j<CoroutineContext> jVar4, j<CoroutineContext> jVar5, j<Integer> jVar6, j<RecommenderTempItineraryResponsePublisher> jVar7, j<MalformedFlexItemsLogger> jVar8, j<o> jVar9) {
        this.recommenderManagerProvider = jVar;
        this.genieDayCacheProvider = jVar2;
        this.mapperProvider = jVar3;
        this.ioContextProvider = jVar4;
        this.mainContextProvider = jVar5;
        this.cacheTTLInSecondsProvider = jVar6;
        this.responsePublisherProvider = jVar7;
        this.flexItemsLoggerProvider = jVar8;
        this.crashHelperProvider = jVar9;
    }

    public static RecommenderAggregatorGenieDayRepository_Factory create(j<RecommenderManager> jVar, j<RecommenderBuildItineraryCache> jVar2, j<ModelMapper<RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput, RecommenderGenieDay>> jVar3, j<CoroutineContext> jVar4, j<CoroutineContext> jVar5, j<Integer> jVar6, j<RecommenderTempItineraryResponsePublisher> jVar7, j<MalformedFlexItemsLogger> jVar8, j<o> jVar9) {
        return new RecommenderAggregatorGenieDayRepository_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static RecommenderAggregatorGenieDayRepository newInstance(RecommenderManager recommenderManager, RecommenderBuildItineraryCache recommenderBuildItineraryCache, ModelMapper<RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput, RecommenderGenieDay> modelMapper, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, int i, RecommenderTempItineraryResponsePublisher recommenderTempItineraryResponsePublisher, MalformedFlexItemsLogger malformedFlexItemsLogger, o oVar) {
        return new RecommenderAggregatorGenieDayRepository(recommenderManager, recommenderBuildItineraryCache, modelMapper, coroutineContext, coroutineContext2, i, recommenderTempItineraryResponsePublisher, malformedFlexItemsLogger, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderAggregatorGenieDayRepository m261get() {
        return newInstance((RecommenderManager) this.recommenderManagerProvider.get(), (RecommenderBuildItineraryCache) this.genieDayCacheProvider.get(), (ModelMapper) this.mapperProvider.get(), (CoroutineContext) this.ioContextProvider.get(), (CoroutineContext) this.mainContextProvider.get(), ((Integer) this.cacheTTLInSecondsProvider.get()).intValue(), (RecommenderTempItineraryResponsePublisher) this.responsePublisherProvider.get(), (MalformedFlexItemsLogger) this.flexItemsLoggerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
