package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.core.fragments.OpeningFragment;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public abstract class RecommenderBindingModule_ContributeOpeningFragment {

    public interface OpeningFragmentSubcomponent extends dagger.android.b<OpeningFragment> {

        public interface Factory extends dagger.android.b.a<OpeningFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private RecommenderBindingModule_ContributeOpeningFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OpeningFragmentSubcomponent.Factory factory);
}
