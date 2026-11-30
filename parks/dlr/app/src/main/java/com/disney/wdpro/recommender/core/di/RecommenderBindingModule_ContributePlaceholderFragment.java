package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.core.fragments.PlaceholderFragment;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public abstract class RecommenderBindingModule_ContributePlaceholderFragment {

    public interface PlaceholderFragmentSubcomponent extends dagger.android.b<PlaceholderFragment> {

        public interface Factory extends dagger.android.b.a<PlaceholderFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private RecommenderBindingModule_ContributePlaceholderFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PlaceholderFragmentSubcomponent.Factory factory);
}
