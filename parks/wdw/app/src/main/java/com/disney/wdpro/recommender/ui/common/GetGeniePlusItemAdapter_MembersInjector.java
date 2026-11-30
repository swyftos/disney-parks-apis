package com.disney.wdpro.recommender.ui.common;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: classes26.dex */
public final class GetGeniePlusItemAdapter_MembersInjector implements im0.b<GetGeniePlusItemAdapter> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<PicassoUtils> picassoUtilsProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;

    private GetGeniePlusItemAdapter_MembersInjector(jm0.j<RecommenderThemer> jVar, jm0.j<PicassoUtils> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.recommenderThemerProvider = jVar;
        this.picassoUtilsProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static im0.b<GetGeniePlusItemAdapter> create(jm0.j<RecommenderThemer> jVar, jm0.j<PicassoUtils> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3) {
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
