package com.disney.wdpro.recommender.ui.get_ea;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetExpeditedAccessItemAdapter_MembersInjector implements b<GetExpeditedAccessItemAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<RecommenderThemer> themerProvider;

    private GetExpeditedAccessItemAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.picassoUtilsProvider = jVar3;
    }

    public static b<GetExpeditedAccessItemAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        return new GetExpeditedAccessItemAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectFacilityManager(GetExpeditedAccessItemAdapter getExpeditedAccessItemAdapter, FacilityManager facilityManager) {
        getExpeditedAccessItemAdapter.facilityManager = facilityManager;
    }

    public static void injectPicassoUtils(GetExpeditedAccessItemAdapter getExpeditedAccessItemAdapter, PicassoUtils picassoUtils) {
        getExpeditedAccessItemAdapter.picassoUtils = picassoUtils;
    }

    public static void injectThemer(GetExpeditedAccessItemAdapter getExpeditedAccessItemAdapter, RecommenderThemer recommenderThemer) {
        getExpeditedAccessItemAdapter.themer = recommenderThemer;
    }

    public void injectMembers(GetExpeditedAccessItemAdapter getExpeditedAccessItemAdapter) {
        injectThemer(getExpeditedAccessItemAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(getExpeditedAccessItemAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectPicassoUtils(getExpeditedAccessItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
    }
}
