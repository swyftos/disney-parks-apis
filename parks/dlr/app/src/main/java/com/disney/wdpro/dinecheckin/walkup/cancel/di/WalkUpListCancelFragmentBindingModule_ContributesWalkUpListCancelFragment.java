package com.disney.wdpro.dinecheckin.walkup.cancel.di;

import com.disney.wdpro.dinecheckin.walkup.cancel.WalkUpListCancelFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class WalkUpListCancelFragmentBindingModule_ContributesWalkUpListCancelFragment {

    public interface WalkUpListCancelFragmentSubcomponent extends b<WalkUpListCancelFragment> {

        public interface Factory extends b.a<WalkUpListCancelFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private WalkUpListCancelFragmentBindingModule_ContributesWalkUpListCancelFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WalkUpListCancelFragmentSubcomponent.Factory factory);
}
