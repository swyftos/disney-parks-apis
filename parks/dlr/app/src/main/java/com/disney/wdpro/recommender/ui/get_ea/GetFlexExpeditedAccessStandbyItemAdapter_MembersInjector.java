package com.disney.wdpro.recommender.ui.get_ea;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetFlexExpeditedAccessStandbyItemAdapter_MembersInjector implements b<GetFlexExpeditedAccessStandbyItemAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<RecommenderThemer> themerProvider;

    private GetFlexExpeditedAccessStandbyItemAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.picassoUtilsProvider = jVar3;
    }

    public static b<GetFlexExpeditedAccessStandbyItemAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        return new GetFlexExpeditedAccessStandbyItemAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectFacilityManager(GetFlexExpeditedAccessStandbyItemAdapter getFlexExpeditedAccessStandbyItemAdapter, FacilityManager facilityManager) {
        getFlexExpeditedAccessStandbyItemAdapter.facilityManager = facilityManager;
    }

    public static void injectPicassoUtils(GetFlexExpeditedAccessStandbyItemAdapter getFlexExpeditedAccessStandbyItemAdapter, PicassoUtils picassoUtils) {
        getFlexExpeditedAccessStandbyItemAdapter.picassoUtils = picassoUtils;
    }

    public static void injectThemer(GetFlexExpeditedAccessStandbyItemAdapter getFlexExpeditedAccessStandbyItemAdapter, RecommenderThemer recommenderThemer) {
        getFlexExpeditedAccessStandbyItemAdapter.themer = recommenderThemer;
    }

    public void injectMembers(GetFlexExpeditedAccessStandbyItemAdapter getFlexExpeditedAccessStandbyItemAdapter) {
        injectThemer(getFlexExpeditedAccessStandbyItemAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(getFlexExpeditedAccessStandbyItemAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectPicassoUtils(getFlexExpeditedAccessStandbyItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
    }
}
