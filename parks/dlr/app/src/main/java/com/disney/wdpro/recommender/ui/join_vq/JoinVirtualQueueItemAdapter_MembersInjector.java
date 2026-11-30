package com.disney.wdpro.recommender.ui.join_vq;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class JoinVirtualQueueItemAdapter_MembersInjector implements sk0.b<JoinVirtualQueueItemAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<RecommenderThemer> themerProvider;

    private JoinVirtualQueueItemAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.picassoUtilsProvider = jVar3;
    }

    public static sk0.b<JoinVirtualQueueItemAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        return new JoinVirtualQueueItemAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectFacilityManager(JoinVirtualQueueItemAdapter joinVirtualQueueItemAdapter, FacilityManager facilityManager) {
        joinVirtualQueueItemAdapter.facilityManager = facilityManager;
    }

    public static void injectPicassoUtils(JoinVirtualQueueItemAdapter joinVirtualQueueItemAdapter, PicassoUtils picassoUtils) {
        joinVirtualQueueItemAdapter.picassoUtils = picassoUtils;
    }

    public static void injectThemer(JoinVirtualQueueItemAdapter joinVirtualQueueItemAdapter, RecommenderThemer recommenderThemer) {
        joinVirtualQueueItemAdapter.themer = recommenderThemer;
    }

    public void injectMembers(JoinVirtualQueueItemAdapter joinVirtualQueueItemAdapter) {
        injectThemer(joinVirtualQueueItemAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(joinVirtualQueueItemAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectPicassoUtils(joinVirtualQueueItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
    }
}
