package com.disney.wdpro.recommender.ui.peek_views;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.service.business.DestinationCode;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PeekViewExpeditedAccessAdapter_MembersInjector implements b<PeekViewExpeditedAccessAdapter> {
    private final j<DestinationCode> destinationCodeProvider;
    private final j<FacilityManager> facilityManagerProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private PeekViewExpeditedAccessAdapter_MembersInjector(j<FacilityManager> jVar, j<RecommenderThemer> jVar2, j<DestinationCode> jVar3) {
        this.facilityManagerProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.destinationCodeProvider = jVar3;
    }

    public static b<PeekViewExpeditedAccessAdapter> create(j<FacilityManager> jVar, j<RecommenderThemer> jVar2, j<DestinationCode> jVar3) {
        return new PeekViewExpeditedAccessAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectDestinationCode(PeekViewExpeditedAccessAdapter peekViewExpeditedAccessAdapter, DestinationCode destinationCode) {
        peekViewExpeditedAccessAdapter.destinationCode = destinationCode;
    }

    public static void injectFacilityManager(PeekViewExpeditedAccessAdapter peekViewExpeditedAccessAdapter, FacilityManager facilityManager) {
        peekViewExpeditedAccessAdapter.facilityManager = facilityManager;
    }

    public static void injectRecommenderThemer(PeekViewExpeditedAccessAdapter peekViewExpeditedAccessAdapter, RecommenderThemer recommenderThemer) {
        peekViewExpeditedAccessAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(PeekViewExpeditedAccessAdapter peekViewExpeditedAccessAdapter) {
        injectFacilityManager(peekViewExpeditedAccessAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectRecommenderThemer(peekViewExpeditedAccessAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectDestinationCode(peekViewExpeditedAccessAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
