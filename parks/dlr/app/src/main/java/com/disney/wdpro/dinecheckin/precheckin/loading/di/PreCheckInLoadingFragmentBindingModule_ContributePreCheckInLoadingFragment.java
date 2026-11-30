package com.disney.wdpro.dinecheckin.precheckin.loading.di;

import com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class PreCheckInLoadingFragmentBindingModule_ContributePreCheckInLoadingFragment {

    public interface PreCheckInLoadingFragmentSubcomponent extends b<PreCheckInLoadingFragment> {

        public interface Factory extends b.a<PreCheckInLoadingFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PreCheckInLoadingFragmentBindingModule_ContributePreCheckInLoadingFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PreCheckInLoadingFragmentSubcomponent.Factory factory);
}
