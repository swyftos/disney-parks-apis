package com.disney.wdpro.recommender.core.di;

import android.content.SharedPreferences;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.core.manager.dashboard.helper.RecommenderHomeTileInfoHelper;
import com.disney.wdpro.recommender.core.repository.RecommenderGetHomeTileRepository;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideGetHomeTileRepository$recommender_lib_releaseFactory implements tk0.e<RecommenderGetHomeTileRepository> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<RecommenderHomeTileInfoHelper> homeTileInfoHelperProvider;
    private final tk0.j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final RecommenderModule module;
    private final tk0.j<RecommenderGenieVASServiceApi> recommenderGenieVASServiceApiProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;

    private RecommenderModule_ProvideGetHomeTileRepository$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<RecommenderHomeTileInfoHelper> jVar, tk0.j<RecommenderGenieVASServiceApi> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<SharedPreferences> jVar4, tk0.j<MAParkAppConfiguration> jVar5) {
        this.module = recommenderModule;
        this.homeTileInfoHelperProvider = jVar;
        this.recommenderGenieVASServiceApiProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.sharedPreferencesProvider = jVar4;
        this.maParkAppConfigurationProvider = jVar5;
    }

    public static RecommenderModule_ProvideGetHomeTileRepository$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<RecommenderHomeTileInfoHelper> jVar, tk0.j<RecommenderGenieVASServiceApi> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<SharedPreferences> jVar4, tk0.j<MAParkAppConfiguration> jVar5) {
        return new RecommenderModule_ProvideGetHomeTileRepository$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static RecommenderGetHomeTileRepository provideGetHomeTileRepository$recommender_lib_release(RecommenderModule recommenderModule, RecommenderHomeTileInfoHelper recommenderHomeTileInfoHelper, RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, com.disney.wdpro.httpclient.authentication.f fVar, SharedPreferences sharedPreferences, MAParkAppConfiguration mAParkAppConfiguration) {
        return (RecommenderGetHomeTileRepository) tk0.i.e(recommenderModule.provideGetHomeTileRepository$recommender_lib_release(recommenderHomeTileInfoHelper, recommenderGenieVASServiceApi, fVar, sharedPreferences, mAParkAppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGetHomeTileRepository m82get() {
        return provideGetHomeTileRepository$recommender_lib_release(this.module, (RecommenderHomeTileInfoHelper) this.homeTileInfoHelperProvider.get(), (RecommenderGenieVASServiceApi) this.recommenderGenieVASServiceApiProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get());
    }
}
