package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class WalkUpListFragmentBindingModule_ContributesWalkUpListFragment {

    public interface WalkUpListFragmentSubcomponent extends b<WalkUpListFragment> {

        public interface Factory extends b.a<WalkUpListFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private WalkUpListFragmentBindingModule_ContributesWalkUpListFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WalkUpListFragmentSubcomponent.Factory factory);
}
