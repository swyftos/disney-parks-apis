package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.core.fragments.MustDoFragment;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public abstract class RecommenderBindingModule_ContributeMustDoFragment {

    public interface MustDoFragmentSubcomponent extends dagger.android.b<MustDoFragment> {

        public interface Factory extends dagger.android.b.a<MustDoFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private RecommenderBindingModule_ContributeMustDoFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MustDoFragmentSubcomponent.Factory factory);
}
