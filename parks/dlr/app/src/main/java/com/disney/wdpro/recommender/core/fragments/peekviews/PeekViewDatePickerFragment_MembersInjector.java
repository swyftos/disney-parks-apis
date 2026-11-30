package com.disney.wdpro.recommender.core.fragments.peekviews;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.DatePickerAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class PeekViewDatePickerFragment_MembersInjector implements sk0.b<PeekViewDatePickerFragment> {
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<DatePickerAnalytics> datePickerAnalyticsProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<RecommenderThemer> themerProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private PeekViewDatePickerFragment_MembersInjector(tk0.j<RecommenderThemer> jVar, tk0.j<x> jVar2, tk0.j<RecommenderThemer> jVar3, tk0.j<DatePickerAnalytics> jVar4, tk0.j<ItineraryAnalytics> jVar5, tk0.j<AnalyticsUtils> jVar6, tk0.j<DateTimeUtils> jVar7, tk0.j<u1.c> jVar8) {
        this.themerProvider = jVar;
        this.timeProvider = jVar2;
        this.recommenderThemerProvider = jVar3;
        this.datePickerAnalyticsProvider = jVar4;
        this.itineraryAnalyticsProvider = jVar5;
        this.analyticsUtilsProvider = jVar6;
        this.dateTimeUtilsProvider = jVar7;
        this.viewModelFactoryProvider = jVar8;
    }

    public static sk0.b<PeekViewDatePickerFragment> create(tk0.j<RecommenderThemer> jVar, tk0.j<x> jVar2, tk0.j<RecommenderThemer> jVar3, tk0.j<DatePickerAnalytics> jVar4, tk0.j<ItineraryAnalytics> jVar5, tk0.j<AnalyticsUtils> jVar6, tk0.j<DateTimeUtils> jVar7, tk0.j<u1.c> jVar8) {
        return new PeekViewDatePickerFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectAnalyticsUtils(PeekViewDatePickerFragment peekViewDatePickerFragment, AnalyticsUtils analyticsUtils) {
        peekViewDatePickerFragment.analyticsUtils = analyticsUtils;
    }

    public static void injectDatePickerAnalytics(PeekViewDatePickerFragment peekViewDatePickerFragment, DatePickerAnalytics datePickerAnalytics) {
        peekViewDatePickerFragment.datePickerAnalytics = datePickerAnalytics;
    }

    public static void injectDateTimeUtils(PeekViewDatePickerFragment peekViewDatePickerFragment, DateTimeUtils dateTimeUtils) {
        peekViewDatePickerFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectItineraryAnalytics(PeekViewDatePickerFragment peekViewDatePickerFragment, ItineraryAnalytics itineraryAnalytics) {
        peekViewDatePickerFragment.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectRecommenderThemer(PeekViewDatePickerFragment peekViewDatePickerFragment, RecommenderThemer recommenderThemer) {
        peekViewDatePickerFragment.recommenderThemer = recommenderThemer;
    }

    public static void injectViewModelFactory(PeekViewDatePickerFragment peekViewDatePickerFragment, u1.c cVar) {
        peekViewDatePickerFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PeekViewDatePickerFragment peekViewDatePickerFragment) {
        PeekViewModalFragment_MembersInjector.injectThemer(peekViewDatePickerFragment, (RecommenderThemer) this.themerProvider.get());
        PeekViewModalFragment_MembersInjector.injectTime(peekViewDatePickerFragment, (x) this.timeProvider.get());
        injectRecommenderThemer(peekViewDatePickerFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectDatePickerAnalytics(peekViewDatePickerFragment, (DatePickerAnalytics) this.datePickerAnalyticsProvider.get());
        injectItineraryAnalytics(peekViewDatePickerFragment, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
        injectAnalyticsUtils(peekViewDatePickerFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectDateTimeUtils(peekViewDatePickerFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectViewModelFactory(peekViewDatePickerFragment, (u1.c) this.viewModelFactoryProvider.get());
    }
}
