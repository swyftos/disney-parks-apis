package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class WalkUpSearchFragmentBindingModule_ContributesWalkUpSearchFragment {

    public interface WalkUpSearchFragmentSubcomponent extends b<WalkUpSearchFragment> {

        public interface Factory extends b.a<WalkUpSearchFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private WalkUpSearchFragmentBindingModule_ContributesWalkUpSearchFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WalkUpSearchFragmentSubcomponent.Factory factory);
}
