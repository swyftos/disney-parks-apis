package com.disney.wdpro.recommender.core.di;

import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.core.manager.dashboard.helper.RecommenderHomeTileInfoHelper;
import com.disney.wdpro.recommender.core.repository.RecommenderGetHomeTileRepository;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderModule_ProvideGetHomeTileRepository$recommender_lib_releaseFactory implements jm0.e<RecommenderGetHomeTileRepository> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<RecommenderHomeTileInfoHelper> homeTileInfoHelperProvider;
    private final jm0.j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final RecommenderModule module;
    private final jm0.j<RecommenderGenieVASServiceApi> recommenderGenieVASServiceApiProvider;
    private final jm0.j<SharedPreferences> sharedPreferencesProvider;

    private RecommenderModule_ProvideGetHomeTileRepository$recommender_lib_releaseFactory(RecommenderModule recommenderModule, jm0.j<RecommenderHomeTileInfoHelper> jVar, jm0.j<RecommenderGenieVASServiceApi> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<SharedPreferences> jVar4, jm0.j<MAParkAppConfiguration> jVar5) {
        this.module = recommenderModule;
        this.homeTileInfoHelperProvider = jVar;
        this.recommenderGenieVASServiceApiProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.sharedPreferencesProvider = jVar4;
        this.maParkAppConfigurationProvider = jVar5;
    }

    public static RecommenderModule_ProvideGetHomeTileRepository$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, jm0.j<RecommenderHomeTileInfoHelper> jVar, jm0.j<RecommenderGenieVASServiceApi> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<SharedPreferences> jVar4, jm0.j<MAParkAppConfiguration> jVar5) {
        return new RecommenderModule_ProvideGetHomeTileRepository$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static RecommenderGetHomeTileRepository provideGetHomeTileRepository$recommender_lib_release(RecommenderModule recommenderModule, RecommenderHomeTileInfoHelper recommenderHomeTileInfoHelper, RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, AuthenticationManager authenticationManager, SharedPreferences sharedPreferences, MAParkAppConfiguration mAParkAppConfiguration) {
        return (RecommenderGetHomeTileRepository) jm0.i.e(recommenderModule.provideGetHomeTileRepository$recommender_lib_release(recommenderHomeTileInfoHelper, recommenderGenieVASServiceApi, authenticationManager, sharedPreferences, mAParkAppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGetHomeTileRepository m82get() {
        return provideGetHomeTileRepository$recommender_lib_release(this.module, (RecommenderHomeTileInfoHelper) this.homeTileInfoHelperProvider.get(), (RecommenderGenieVASServiceApi) this.recommenderGenieVASServiceApiProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get());
    }
}
