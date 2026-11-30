package com.disney.wdpro.recommender.ui.join_vq;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class JoinVirtualQueueStandbyItemAdapter_MembersInjector implements sk0.b<JoinVirtualQueueStandbyItemAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<RecommenderThemer> themerProvider;

    private JoinVirtualQueueStandbyItemAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.picassoUtilsProvider = jVar3;
    }

    public static sk0.b<JoinVirtualQueueStandbyItemAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        return new JoinVirtualQueueStandbyItemAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectFacilityManager(JoinVirtualQueueStandbyItemAdapter joinVirtualQueueStandbyItemAdapter, FacilityManager facilityManager) {
        joinVirtualQueueStandbyItemAdapter.facilityManager = facilityManager;
    }

    public static void injectPicassoUtils(JoinVirtualQueueStandbyItemAdapter joinVirtualQueueStandbyItemAdapter, PicassoUtils picassoUtils) {
        joinVirtualQueueStandbyItemAdapter.picassoUtils = picassoUtils;
    }

    public static void injectThemer(JoinVirtualQueueStandbyItemAdapter joinVirtualQueueStandbyItemAdapter, RecommenderThemer recommenderThemer) {
        joinVirtualQueueStandbyItemAdapter.themer = recommenderThemer;
    }

    public void injectMembers(JoinVirtualQueueStandbyItemAdapter joinVirtualQueueStandbyItemAdapter) {
        injectThemer(joinVirtualQueueStandbyItemAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(joinVirtualQueueStandbyItemAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectPicassoUtils(joinVirtualQueueStandbyItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
    }
}
