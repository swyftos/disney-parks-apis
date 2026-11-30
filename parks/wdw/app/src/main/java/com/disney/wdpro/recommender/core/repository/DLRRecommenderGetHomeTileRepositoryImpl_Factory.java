package com.disney.wdpro.recommender.core.repository;

import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.core.manager.dashboard.helper.RecommenderHomeTileInfoHelper;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class DLRRecommenderGetHomeTileRepositoryImpl_Factory implements e<DLRRecommenderGetHomeTileRepositoryImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<RecommenderHomeTileInfoHelper> homeTileInfoHelperProvider;
    private final j<RecommenderGenieVASServiceApi> recommenderServiceApiProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private DLRRecommenderGetHomeTileRepositoryImpl_Factory(j<RecommenderHomeTileInfoHelper> jVar, j<RecommenderGenieVASServiceApi> jVar2, j<AuthenticationManager> jVar3, j<SharedPreferences> jVar4) {
        this.homeTileInfoHelperProvider = jVar;
        this.recommenderServiceApiProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.sharedPreferencesProvider = jVar4;
    }

    public static DLRRecommenderGetHomeTileRepositoryImpl_Factory create(j<RecommenderHomeTileInfoHelper> jVar, j<RecommenderGenieVASServiceApi> jVar2, j<AuthenticationManager> jVar3, j<SharedPreferences> jVar4) {
        return new DLRRecommenderGetHomeTileRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DLRRecommenderGetHomeTileRepositoryImpl newInstance(RecommenderHomeTileInfoHelper recommenderHomeTileInfoHelper, RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, AuthenticationManager authenticationManager, SharedPreferences sharedPreferences) {
        return new DLRRecommenderGetHomeTileRepositoryImpl(recommenderHomeTileInfoHelper, recommenderGenieVASServiceApi, authenticationManager, sharedPreferences);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DLRRecommenderGetHomeTileRepositoryImpl m154get() {
        return newInstance((RecommenderHomeTileInfoHelper) this.homeTileInfoHelperProvider.get(), (RecommenderGenieVASServiceApi) this.recommenderServiceApiProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get());
    }
}
