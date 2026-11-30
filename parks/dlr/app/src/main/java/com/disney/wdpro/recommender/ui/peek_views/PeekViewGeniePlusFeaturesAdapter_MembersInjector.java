package com.disney.wdpro.recommender.ui.peek_views;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.service.business.DestinationCode;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PeekViewGeniePlusFeaturesAdapter_MembersInjector implements b<PeekViewGeniePlusFeaturesAdapter> {
    private final j<DestinationCode> destinationCodeProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private PeekViewGeniePlusFeaturesAdapter_MembersInjector(j<DestinationCode> jVar, j<RecommenderThemer> jVar2) {
        this.destinationCodeProvider = jVar;
        this.recommenderThemerProvider = jVar2;
    }

    public static b<PeekViewGeniePlusFeaturesAdapter> create(j<DestinationCode> jVar, j<RecommenderThemer> jVar2) {
        return new PeekViewGeniePlusFeaturesAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectDestinationCode(PeekViewGeniePlusFeaturesAdapter peekViewGeniePlusFeaturesAdapter, DestinationCode destinationCode) {
        peekViewGeniePlusFeaturesAdapter.destinationCode = destinationCode;
    }

    public static void injectRecommenderThemer(PeekViewGeniePlusFeaturesAdapter peekViewGeniePlusFeaturesAdapter, RecommenderThemer recommenderThemer) {
        peekViewGeniePlusFeaturesAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(PeekViewGeniePlusFeaturesAdapter peekViewGeniePlusFeaturesAdapter) {
        injectDestinationCode(peekViewGeniePlusFeaturesAdapter, (DestinationCode) this.destinationCodeProvider.get());
        injectRecommenderThemer(peekViewGeniePlusFeaturesAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
