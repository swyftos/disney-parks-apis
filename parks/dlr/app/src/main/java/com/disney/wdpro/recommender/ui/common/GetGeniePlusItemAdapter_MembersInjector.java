package com.disney.wdpro.recommender.ui.common;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetGeniePlusItemAdapter_MembersInjector implements sk0.b<GetGeniePlusItemAdapter> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private GetGeniePlusItemAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar, tk0.j<PicassoUtils> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.recommenderThemerProvider = jVar;
        this.picassoUtilsProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static sk0.b<GetGeniePlusItemAdapter> create(tk0.j<RecommenderThemer> jVar, tk0.j<PicassoUtils> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new GetGeniePlusItemAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectAppVersionUtils(GetGeniePlusItemAdapter getGeniePlusItemAdapter, com.disney.wdpro.commons.utils.a aVar) {
        getGeniePlusItemAdapter.appVersionUtils = aVar;
    }

    public static void injectPicassoUtils(GetGeniePlusItemAdapter getGeniePlusItemAdapter, PicassoUtils picassoUtils) {
        getGeniePlusItemAdapter.picassoUtils = picassoUtils;
    }

    public static void injectRecommenderThemer(GetGeniePlusItemAdapter getGeniePlusItemAdapter, RecommenderThemer recommenderThemer) {
        getGeniePlusItemAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(GetGeniePlusItemAdapter getGeniePlusItemAdapter) {
        injectRecommenderThemer(getGeniePlusItemAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectPicassoUtils(getGeniePlusItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectAppVersionUtils(getGeniePlusItemAdapter, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
