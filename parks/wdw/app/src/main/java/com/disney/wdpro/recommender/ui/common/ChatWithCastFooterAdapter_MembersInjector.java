package com.disney.wdpro.recommender.ui.common;

import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: classes26.dex */
public final class ChatWithCastFooterAdapter_MembersInjector implements im0.b<ChatWithCastFooterAdapter> {
    private final jm0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;

    private ChatWithCastFooterAdapter_MembersInjector(jm0.j<RecommenderThemer> jVar, jm0.j<ItineraryAnalytics> jVar2) {
        this.recommenderThemerProvider = jVar;
        this.itineraryAnalyticsProvider = jVar2;
    }

    public static im0.b<ChatWithCastFooterAdapter> create(jm0.j<RecommenderThemer> jVar, jm0.j<ItineraryAnalytics> jVar2) {
        return new ChatWithCastFooterAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectItineraryAnalytics(ChatWithCastFooterAdapter chatWithCastFooterAdapter, ItineraryAnalytics itineraryAnalytics) {
        chatWithCastFooterAdapter.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectRecommenderThemer(ChatWithCastFooterAdapter chatWithCastFooterAdapter, RecommenderThemer recommenderThemer) {
        chatWithCastFooterAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ChatWithCastFooterAdapter chatWithCastFooterAdapter) {
        injectRecommenderThemer(chatWithCastFooterAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectItineraryAnalytics(chatWithCastFooterAdapter, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
    }
}
