package com.disney.wdpro.recommender.core.manager.dashboard;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import com.disney.wdpro.recommender.services.RecommenderServiceApi;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderVirtualQueueDashboardProviderImpl_Factory implements tk0.e<RecommenderVirtualQueueDashboardProviderImpl> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<RecommenderLocationRegionRepository> locationRegionRepositoryProvider;
    private final tk0.j<RecommenderServiceApi> recommenderServiceApiProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<x> timeProvider;

    private RecommenderVirtualQueueDashboardProviderImpl_Factory(tk0.j<Context> jVar, tk0.j<RecommenderServiceApi> jVar2, tk0.j<RecommenderThemer> jVar3, tk0.j<SharedPreferences> jVar4, tk0.j<x> jVar5, tk0.j<com.disney.wdpro.commons.utils.a> jVar6, tk0.j<FacilityManager> jVar7, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar8, tk0.j<RecommenderLocationRegionRepository> jVar9, tk0.j<o> jVar10) {
        this.contextProvider = jVar;
        this.recommenderServiceApiProvider = jVar2;
        this.recommenderThemerProvider = jVar3;
        this.sharedPreferencesProvider = jVar4;
        this.timeProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
        this.facilityManagerProvider = jVar7;
        this.authenticationManagerProvider = jVar8;
        this.locationRegionRepositoryProvider = jVar9;
        this.crashHelperProvider = jVar10;
    }

    public static RecommenderVirtualQueueDashboardProviderImpl_Factory create(tk0.j<Context> jVar, tk0.j<RecommenderServiceApi> jVar2, tk0.j<RecommenderThemer> jVar3, tk0.j<SharedPreferences> jVar4, tk0.j<x> jVar5, tk0.j<com.disney.wdpro.commons.utils.a> jVar6, tk0.j<FacilityManager> jVar7, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar8, tk0.j<RecommenderLocationRegionRepository> jVar9, tk0.j<o> jVar10) {
        return new RecommenderVirtualQueueDashboardProviderImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static RecommenderVirtualQueueDashboardProviderImpl newInstance(Context context, RecommenderServiceApi recommenderServiceApi, RecommenderThemer recommenderThemer, SharedPreferences sharedPreferences, x xVar, com.disney.wdpro.commons.utils.a aVar, FacilityManager facilityManager, com.disney.wdpro.httpclient.authentication.f fVar, RecommenderLocationRegionRepository recommenderLocationRegionRepository, o oVar) {
        return new RecommenderVirtualQueueDashboardProviderImpl(context, recommenderServiceApi, recommenderThemer, sharedPreferences, xVar, aVar, facilityManager, fVar, recommenderLocationRegionRepository, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderVirtualQueueDashboardProviderImpl m140get() {
        return newInstance((Context) this.contextProvider.get(), (RecommenderServiceApi) this.recommenderServiceApiProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (FacilityManager) this.facilityManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (RecommenderLocationRegionRepository) this.locationRegionRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
