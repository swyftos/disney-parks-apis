package com.disney.wdpro.recommender.core.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideOnboardingViewModel$recommender_lib_releaseFactory implements tk0.e<r1> {
    private final tk0.j<OldOnboardingViewModel> modelProvider;
    private final RecommenderModule module;

    private RecommenderModule_ProvideOnboardingViewModel$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<OldOnboardingViewModel> jVar) {
        this.module = recommenderModule;
        this.modelProvider = jVar;
    }

    public static RecommenderModule_ProvideOnboardingViewModel$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<OldOnboardingViewModel> jVar) {
        return new RecommenderModule_ProvideOnboardingViewModel$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static r1 provideOnboardingViewModel$recommender_lib_release(RecommenderModule recommenderModule, OldOnboardingViewModel oldOnboardingViewModel) {
        return (r1) tk0.i.e(recommenderModule.provideOnboardingViewModel$recommender_lib_release(oldOnboardingViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m87get() {
        return provideOnboardingViewModel$recommender_lib_release(this.module, (OldOnboardingViewModel) this.modelProvider.get());
    }
}
