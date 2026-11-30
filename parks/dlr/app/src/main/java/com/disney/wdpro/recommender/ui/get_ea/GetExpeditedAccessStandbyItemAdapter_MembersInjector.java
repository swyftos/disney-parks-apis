package com.disney.wdpro.recommender.ui.get_ea;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetExpeditedAccessStandbyItemAdapter_MembersInjector implements b<GetExpeditedAccessStandbyItemAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<RecommenderThemer> themerProvider;

    private GetExpeditedAccessStandbyItemAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.picassoUtilsProvider = jVar3;
    }

    public static b<GetExpeditedAccessStandbyItemAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        return new GetExpeditedAccessStandbyItemAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectFacilityManager(GetExpeditedAccessStandbyItemAdapter getExpeditedAccessStandbyItemAdapter, FacilityManager facilityManager) {
        getExpeditedAccessStandbyItemAdapter.facilityManager = facilityManager;
    }

    public static void injectPicassoUtils(GetExpeditedAccessStandbyItemAdapter getExpeditedAccessStandbyItemAdapter, PicassoUtils picassoUtils) {
        getExpeditedAccessStandbyItemAdapter.picassoUtils = picassoUtils;
    }

    public static void injectThemer(GetExpeditedAccessStandbyItemAdapter getExpeditedAccessStandbyItemAdapter, RecommenderThemer recommenderThemer) {
        getExpeditedAccessStandbyItemAdapter.themer = recommenderThemer;
    }

    public void injectMembers(GetExpeditedAccessStandbyItemAdapter getExpeditedAccessStandbyItemAdapter) {
        injectThemer(getExpeditedAccessStandbyItemAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(getExpeditedAccessStandbyItemAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectPicassoUtils(getExpeditedAccessStandbyItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
    }
}
