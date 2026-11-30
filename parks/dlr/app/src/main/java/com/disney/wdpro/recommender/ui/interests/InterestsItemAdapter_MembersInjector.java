package com.disney.wdpro.recommender.ui.interests;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class InterestsItemAdapter_MembersInjector implements b<InterestsItemAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private InterestsItemAdapter_MembersInjector(j<PicassoUtils> jVar, j<RecommenderThemer> jVar2, j<FacilityManager> jVar3) {
        this.picassoUtilsProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.facilityManagerProvider = jVar3;
    }

    public static b<InterestsItemAdapter> create(j<PicassoUtils> jVar, j<RecommenderThemer> jVar2, j<FacilityManager> jVar3) {
        return new InterestsItemAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectFacilityManager(InterestsItemAdapter interestsItemAdapter, FacilityManager facilityManager) {
        interestsItemAdapter.facilityManager = facilityManager;
    }

    public static void injectPicassoUtils(InterestsItemAdapter interestsItemAdapter, PicassoUtils picassoUtils) {
        interestsItemAdapter.picassoUtils = picassoUtils;
    }

    public static void injectRecommenderThemer(InterestsItemAdapter interestsItemAdapter, RecommenderThemer recommenderThemer) {
        interestsItemAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(InterestsItemAdapter interestsItemAdapter) {
        injectPicassoUtils(interestsItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectRecommenderThemer(interestsItemAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectFacilityManager(interestsItemAdapter, (FacilityManager) this.facilityManagerProvider.get());
    }
}
