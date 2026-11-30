package com.disney.wdpro.recommender.ui.peek_views.expedited_access;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PeekViewExpeditedAccessItemAdapter_MembersInjector implements b<PeekViewExpeditedAccessItemAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<RecommenderThemer> themerProvider;

    private PeekViewExpeditedAccessItemAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3, j<RecommenderThemer> jVar4) {
        this.themerProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.picassoUtilsProvider = jVar3;
        this.recommenderThemerProvider = jVar4;
    }

    public static b<PeekViewExpeditedAccessItemAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<PicassoUtils> jVar3, j<RecommenderThemer> jVar4) {
        return new PeekViewExpeditedAccessItemAdapter_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectFacilityManager(PeekViewExpeditedAccessItemAdapter peekViewExpeditedAccessItemAdapter, FacilityManager facilityManager) {
        peekViewExpeditedAccessItemAdapter.facilityManager = facilityManager;
    }

    public static void injectPicassoUtils(PeekViewExpeditedAccessItemAdapter peekViewExpeditedAccessItemAdapter, PicassoUtils picassoUtils) {
        peekViewExpeditedAccessItemAdapter.picassoUtils = picassoUtils;
    }

    public static void injectRecommenderThemer(PeekViewExpeditedAccessItemAdapter peekViewExpeditedAccessItemAdapter, RecommenderThemer recommenderThemer) {
        peekViewExpeditedAccessItemAdapter.recommenderThemer = recommenderThemer;
    }

    public static void injectThemer(PeekViewExpeditedAccessItemAdapter peekViewExpeditedAccessItemAdapter, RecommenderThemer recommenderThemer) {
        peekViewExpeditedAccessItemAdapter.themer = recommenderThemer;
    }

    public void injectMembers(PeekViewExpeditedAccessItemAdapter peekViewExpeditedAccessItemAdapter) {
        injectThemer(peekViewExpeditedAccessItemAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(peekViewExpeditedAccessItemAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectPicassoUtils(peekViewExpeditedAccessItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectRecommenderThemer(peekViewExpeditedAccessItemAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
