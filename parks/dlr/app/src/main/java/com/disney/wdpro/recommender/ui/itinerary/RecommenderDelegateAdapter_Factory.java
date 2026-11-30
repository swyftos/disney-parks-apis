package com.disney.wdpro.recommender.ui.itinerary;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.SubMenuAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.domain.usecases.RecommenderVQStatusUseCase;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderDelegateAdapter_Factory implements tk0.e<RecommenderDelegateAdapter> {
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderVQStatusUseCase> recommenderVQStatusUseCaseProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<SubMenuAnalytics> subMenuAnalyticsProvider;
    private final tk0.j<RecommenderThemer> themerProvider;

    private RecommenderDelegateAdapter_Factory(tk0.j<RecommenderThemer> jVar, tk0.j<PicassoUtils> jVar2, tk0.j<DateTimeUtils> jVar3, tk0.j<SubMenuAnalytics> jVar4, tk0.j<SharedPreferences> jVar5, tk0.j<AnalyticsUtils> jVar6, tk0.j<RecommenderVQStatusUseCase> jVar7) {
        this.themerProvider = jVar;
        this.picassoUtilsProvider = jVar2;
        this.dateTimeUtilsProvider = jVar3;
        this.subMenuAnalyticsProvider = jVar4;
        this.sharedPreferencesProvider = jVar5;
        this.analyticsUtilsProvider = jVar6;
        this.recommenderVQStatusUseCaseProvider = jVar7;
    }

    public static RecommenderDelegateAdapter_Factory create(tk0.j<RecommenderThemer> jVar, tk0.j<PicassoUtils> jVar2, tk0.j<DateTimeUtils> jVar3, tk0.j<SubMenuAnalytics> jVar4, tk0.j<SharedPreferences> jVar5, tk0.j<AnalyticsUtils> jVar6, tk0.j<RecommenderVQStatusUseCase> jVar7) {
        return new RecommenderDelegateAdapter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static RecommenderDelegateAdapter newInstance(RecommenderThemer recommenderThemer, PicassoUtils picassoUtils, DateTimeUtils dateTimeUtils, SubMenuAnalytics subMenuAnalytics, SharedPreferences sharedPreferences, AnalyticsUtils analyticsUtils, RecommenderVQStatusUseCase recommenderVQStatusUseCase) {
        return new RecommenderDelegateAdapter(recommenderThemer, picassoUtils, dateTimeUtils, subMenuAnalytics, sharedPreferences, analyticsUtils, recommenderVQStatusUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderDelegateAdapter m50get() {
        return newInstance((RecommenderThemer) this.themerProvider.get(), (PicassoUtils) this.picassoUtilsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (SubMenuAnalytics) this.subMenuAnalyticsProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (AnalyticsUtils) this.analyticsUtilsProvider.get(), (RecommenderVQStatusUseCase) this.recommenderVQStatusUseCaseProvider.get());
    }
}
