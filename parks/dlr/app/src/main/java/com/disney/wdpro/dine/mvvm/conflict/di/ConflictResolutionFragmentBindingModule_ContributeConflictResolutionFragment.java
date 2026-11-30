package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class ConflictResolutionFragmentBindingModule_ContributeConflictResolutionFragment {

    public interface ConflictResolutionFragmentSubcomponent extends b<ConflictResolutionFragment> {

        public interface Factory extends b.a<ConflictResolutionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ConflictResolutionFragmentBindingModule_ContributeConflictResolutionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ConflictResolutionFragmentSubcomponent.Factory factory);
}
