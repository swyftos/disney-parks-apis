package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.core.RecommenderBaseFragment;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public abstract class RecommenderBindingModule_ContributeRecommenderBaseFragment {

    public interface RecommenderBaseFragmentSubcomponent extends dagger.android.b<RecommenderBaseFragment> {

        public interface Factory extends dagger.android.b.a<RecommenderBaseFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private RecommenderBindingModule_ContributeRecommenderBaseFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(RecommenderBaseFragmentSubcomponent.Factory factory);
}
