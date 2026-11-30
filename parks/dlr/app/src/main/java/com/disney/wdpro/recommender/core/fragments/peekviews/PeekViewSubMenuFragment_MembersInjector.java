package com.disney.wdpro.recommender.core.fragments.peekviews;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContentRepository;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.GeniePlusAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.SubMenuAnalytics;
import com.disney.wdpro.recommender.core.di.genie_day.GenieDayOrderInfoRepository;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class PeekViewSubMenuFragment_MembersInjector implements sk0.b<PeekViewSubMenuFragment> {
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<GeniePlusAnalytics> geniePlusAnalyticsProvider;
    private final tk0.j<RecommenderReminderCardContentRepository> gpPurchaseReminderCardContentRepositoryProvider;
    private final tk0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final tk0.j<GenieDayOrderInfoRepository> orderInfoRepositoryProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<SubMenuAnalytics> subMenuAnalyticsProvider;
    private final tk0.j<RecommenderThemer> themerProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private PeekViewSubMenuFragment_MembersInjector(tk0.j<RecommenderThemer> jVar, tk0.j<x> jVar2, tk0.j<RecommenderThemer> jVar3, tk0.j<DateTimeUtils> jVar4, tk0.j<AnalyticsUtils> jVar5, tk0.j<ItineraryAnalytics> jVar6, tk0.j<SubMenuAnalytics> jVar7, tk0.j<GeniePlusAnalytics> jVar8, tk0.j<u1.c> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<com.disney.wdpro.commons.utils.a> jVar11, tk0.j<RecommenderReminderCardContentRepository> jVar12, tk0.j<o> jVar13, tk0.j<GenieDayOrderInfoRepository> jVar14) {
        this.themerProvider = jVar;
        this.timeProvider = jVar2;
        this.recommenderThemerProvider = jVar3;
        this.dateTimeUtilsProvider = jVar4;
        this.analyticsUtilsProvider = jVar5;
        this.itineraryAnalyticsProvider = jVar6;
        this.subMenuAnalyticsProvider = jVar7;
        this.geniePlusAnalyticsProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.destinationCodeProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.gpPurchaseReminderCardContentRepositoryProvider = jVar12;
        this.crashHelperProvider = jVar13;
        this.orderInfoRepositoryProvider = jVar14;
    }

    public static sk0.b<PeekViewSubMenuFragment> create(tk0.j<RecommenderThemer> jVar, tk0.j<x> jVar2, tk0.j<RecommenderThemer> jVar3, tk0.j<DateTimeUtils> jVar4, tk0.j<AnalyticsUtils> jVar5, tk0.j<ItineraryAnalytics> jVar6, tk0.j<SubMenuAnalytics> jVar7, tk0.j<GeniePlusAnalytics> jVar8, tk0.j<u1.c> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<com.disney.wdpro.commons.utils.a> jVar11, tk0.j<RecommenderReminderCardContentRepository> jVar12, tk0.j<o> jVar13, tk0.j<GenieDayOrderInfoRepository> jVar14) {
        return new PeekViewSubMenuFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectAnalyticsUtils(PeekViewSubMenuFragment peekViewSubMenuFragment, AnalyticsUtils analyticsUtils) {
        peekViewSubMenuFragment.analyticsUtils = analyticsUtils;
    }

    public static void injectAppVersionUtils(PeekViewSubMenuFragment peekViewSubMenuFragment, com.disney.wdpro.commons.utils.a aVar) {
        peekViewSubMenuFragment.appVersionUtils = aVar;
    }

    public static void injectCrashHelper(PeekViewSubMenuFragment peekViewSubMenuFragment, o oVar) {
        peekViewSubMenuFragment.crashHelper = oVar;
    }

    public static void injectDateTimeUtils(PeekViewSubMenuFragment peekViewSubMenuFragment, DateTimeUtils dateTimeUtils) {
        peekViewSubMenuFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectDestinationCode(PeekViewSubMenuFragment peekViewSubMenuFragment, DestinationCode destinationCode) {
        peekViewSubMenuFragment.destinationCode = destinationCode;
    }

    public static void injectGeniePlusAnalytics(PeekViewSubMenuFragment peekViewSubMenuFragment, GeniePlusAnalytics geniePlusAnalytics) {
        peekViewSubMenuFragment.geniePlusAnalytics = geniePlusAnalytics;
    }

    public static void injectGpPurchaseReminderCardContentRepository(PeekViewSubMenuFragment peekViewSubMenuFragment, RecommenderReminderCardContentRepository recommenderReminderCardContentRepository) {
        peekViewSubMenuFragment.gpPurchaseReminderCardContentRepository = recommenderReminderCardContentRepository;
    }

    public static void injectItineraryAnalytics(PeekViewSubMenuFragment peekViewSubMenuFragment, ItineraryAnalytics itineraryAnalytics) {
        peekViewSubMenuFragment.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectOrderInfoRepository(PeekViewSubMenuFragment peekViewSubMenuFragment, GenieDayOrderInfoRepository genieDayOrderInfoRepository) {
        peekViewSubMenuFragment.orderInfoRepository = genieDayOrderInfoRepository;
    }

    public static void injectRecommenderThemer(PeekViewSubMenuFragment peekViewSubMenuFragment, RecommenderThemer recommenderThemer) {
        peekViewSubMenuFragment.recommenderThemer = recommenderThemer;
    }

    public static void injectSubMenuAnalytics(PeekViewSubMenuFragment peekViewSubMenuFragment, SubMenuAnalytics subMenuAnalytics) {
        peekViewSubMenuFragment.subMenuAnalytics = subMenuAnalytics;
    }

    public static void injectViewModelFactory(PeekViewSubMenuFragment peekViewSubMenuFragment, u1.c cVar) {
        peekViewSubMenuFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PeekViewSubMenuFragment peekViewSubMenuFragment) {
        PeekViewModalFragment_MembersInjector.injectThemer(peekViewSubMenuFragment, (RecommenderThemer) this.themerProvider.get());
        PeekViewModalFragment_MembersInjector.injectTime(peekViewSubMenuFragment, (x) this.timeProvider.get());
        injectRecommenderThemer(peekViewSubMenuFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectDateTimeUtils(peekViewSubMenuFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectAnalyticsUtils(peekViewSubMenuFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectItineraryAnalytics(peekViewSubMenuFragment, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
        injectSubMenuAnalytics(peekViewSubMenuFragment, (SubMenuAnalytics) this.subMenuAnalyticsProvider.get());
        injectGeniePlusAnalytics(peekViewSubMenuFragment, (GeniePlusAnalytics) this.geniePlusAnalyticsProvider.get());
        injectViewModelFactory(peekViewSubMenuFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectDestinationCode(peekViewSubMenuFragment, (DestinationCode) this.destinationCodeProvider.get());
        injectAppVersionUtils(peekViewSubMenuFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectGpPurchaseReminderCardContentRepository(peekViewSubMenuFragment, (RecommenderReminderCardContentRepository) this.gpPurchaseReminderCardContentRepositoryProvider.get());
        injectCrashHelper(peekViewSubMenuFragment, (o) this.crashHelperProvider.get());
        injectOrderInfoRepository(peekViewSubMenuFragment, (GenieDayOrderInfoRepository) this.orderInfoRepositoryProvider.get());
    }
}
