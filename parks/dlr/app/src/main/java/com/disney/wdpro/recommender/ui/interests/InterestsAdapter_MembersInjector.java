package com.disney.wdpro.recommender.ui.interests;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class InterestsAdapter_MembersInjector implements b<InterestsAdapter> {
    private final j<FacilityManager> facilityManagerProvider;

    private InterestsAdapter_MembersInjector(j<FacilityManager> jVar) {
        this.facilityManagerProvider = jVar;
    }

    public static b<InterestsAdapter> create(j<FacilityManager> jVar) {
        return new InterestsAdapter_MembersInjector(jVar);
    }

    public static void injectFacilityManager(InterestsAdapter interestsAdapter, FacilityManager facilityManager) {
        interestsAdapter.facilityManager = facilityManager;
    }

    public void injectMembers(InterestsAdapter interestsAdapter) {
        injectFacilityManager(interestsAdapter, (FacilityManager) this.facilityManagerProvider.get());
    }
}
