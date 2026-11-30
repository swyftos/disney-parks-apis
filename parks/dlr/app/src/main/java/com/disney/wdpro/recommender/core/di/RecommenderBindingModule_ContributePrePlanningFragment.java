package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.core.fragments.PrePlanningFragment;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public abstract class RecommenderBindingModule_ContributePrePlanningFragment {

    public interface PrePlanningFragmentSubcomponent extends dagger.android.b<PrePlanningFragment> {

        public interface Factory extends dagger.android.b.a<PrePlanningFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private RecommenderBindingModule_ContributePrePlanningFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PrePlanningFragmentSubcomponent.Factory factory);
}
