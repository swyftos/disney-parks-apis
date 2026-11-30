package com.disney.wdpro.recommender.ui.get_ea;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetFlexExpeditedAccessItemAdapter_MembersInjector implements b<GetFlexExpeditedAccessItemAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<RecommenderThemer> themerProvider;

    private GetFlexExpeditedAccessItemAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.picassoUtilsProvider = jVar3;
    }

    public static b<GetFlexExpeditedAccessItemAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3) {
        return new GetFlexExpeditedAccessItemAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectFacilityManager(GetFlexExpeditedAccessItemAdapter getFlexExpeditedAccessItemAdapter, FacilityManager facilityManager) {
        getFlexExpeditedAccessItemAdapter.facilityManager = facilityManager;
    }

    public static void injectPicassoUtils(GetFlexExpeditedAccessItemAdapter getFlexExpeditedAccessItemAdapter, PicassoUtils picassoUtils) {
        getFlexExpeditedAccessItemAdapter.picassoUtils = picassoUtils;
    }

    public static void injectThemer(GetFlexExpeditedAccessItemAdapter getFlexExpeditedAccessItemAdapter, RecommenderThemer recommenderThemer) {
        getFlexExpeditedAccessItemAdapter.themer = recommenderThemer;
    }

    public void injectMembers(GetFlexExpeditedAccessItemAdapter getFlexExpeditedAccessItemAdapter) {
        injectThemer(getFlexExpeditedAccessItemAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(getFlexExpeditedAccessItemAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectPicassoUtils(getFlexExpeditedAccessItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
    }
}
