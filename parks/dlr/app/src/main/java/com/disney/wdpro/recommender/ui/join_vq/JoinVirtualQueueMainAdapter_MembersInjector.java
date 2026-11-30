package com.disney.wdpro.recommender.ui.join_vq;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class JoinVirtualQueueMainAdapter_MembersInjector implements sk0.b<JoinVirtualQueueMainAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<RecommenderThemer> themerProvider;

    private JoinVirtualQueueMainAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
    }

    public static sk0.b<JoinVirtualQueueMainAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2) {
        return new JoinVirtualQueueMainAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectFacilityManager(JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter, FacilityManager facilityManager) {
        joinVirtualQueueMainAdapter.facilityManager = facilityManager;
    }

    public static void injectThemer(JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter, RecommenderThemer recommenderThemer) {
        joinVirtualQueueMainAdapter.themer = recommenderThemer;
    }

    public void injectMembers(JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter) {
        injectThemer(joinVirtualQueueMainAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(joinVirtualQueueMainAdapter, (FacilityManager) this.facilityManagerProvider.get());
    }
}
