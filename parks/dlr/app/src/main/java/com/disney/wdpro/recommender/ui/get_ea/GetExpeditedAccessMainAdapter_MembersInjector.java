package com.disney.wdpro.recommender.ui.get_ea;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetExpeditedAccessMainAdapter_MembersInjector implements b<GetExpeditedAccessMainAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<RecommenderThemer> themerProvider;

    private GetExpeditedAccessMainAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
    }

    public static b<GetExpeditedAccessMainAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2) {
        return new GetExpeditedAccessMainAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectFacilityManager(GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter, FacilityManager facilityManager) {
        getExpeditedAccessMainAdapter.facilityManager = facilityManager;
    }

    public static void injectThemer(GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter, RecommenderThemer recommenderThemer) {
        getExpeditedAccessMainAdapter.themer = recommenderThemer;
    }

    public void injectMembers(GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter) {
        injectThemer(getExpeditedAccessMainAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(getExpeditedAccessMainAdapter, (FacilityManager) this.facilityManagerProvider.get());
    }
}
