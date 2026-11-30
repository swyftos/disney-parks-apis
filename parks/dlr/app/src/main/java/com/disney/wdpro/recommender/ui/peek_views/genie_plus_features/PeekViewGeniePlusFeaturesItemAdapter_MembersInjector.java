package com.disney.wdpro.recommender.ui.peek_views.genie_plus_features;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.service.business.DestinationCode;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PeekViewGeniePlusFeaturesItemAdapter_MembersInjector implements b<PeekViewGeniePlusFeaturesItemAdapter> {
    private final j<DestinationCode> destinationCodeProvider;
    private final j<FacilityManager> facilityManagerProvider;
    private final j<RecommenderThemer> themerProvider;

    private PeekViewGeniePlusFeaturesItemAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<DestinationCode> jVar3) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.destinationCodeProvider = jVar3;
    }

    public static b<PeekViewGeniePlusFeaturesItemAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<DestinationCode> jVar3) {
        return new PeekViewGeniePlusFeaturesItemAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectDestinationCode(PeekViewGeniePlusFeaturesItemAdapter peekViewGeniePlusFeaturesItemAdapter, DestinationCode destinationCode) {
        peekViewGeniePlusFeaturesItemAdapter.destinationCode = destinationCode;
    }

    public static void injectFacilityManager(PeekViewGeniePlusFeaturesItemAdapter peekViewGeniePlusFeaturesItemAdapter, FacilityManager facilityManager) {
        peekViewGeniePlusFeaturesItemAdapter.facilityManager = facilityManager;
    }

    public static void injectThemer(PeekViewGeniePlusFeaturesItemAdapter peekViewGeniePlusFeaturesItemAdapter, RecommenderThemer recommenderThemer) {
        peekViewGeniePlusFeaturesItemAdapter.themer = recommenderThemer;
    }

    public void injectMembers(PeekViewGeniePlusFeaturesItemAdapter peekViewGeniePlusFeaturesItemAdapter) {
        injectThemer(peekViewGeniePlusFeaturesItemAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(peekViewGeniePlusFeaturesItemAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectDestinationCode(peekViewGeniePlusFeaturesItemAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
