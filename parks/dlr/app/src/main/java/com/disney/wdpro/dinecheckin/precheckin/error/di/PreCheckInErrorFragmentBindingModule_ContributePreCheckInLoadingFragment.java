package com.disney.wdpro.dinecheckin.precheckin.error.di;

import com.disney.wdpro.dinecheckin.precheckin.error.PreCheckInErrorFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class PreCheckInErrorFragmentBindingModule_ContributePreCheckInLoadingFragment {

    public interface PreCheckInErrorFragmentSubcomponent extends b<PreCheckInErrorFragment> {

        public interface Factory extends b.a<PreCheckInErrorFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PreCheckInErrorFragmentBindingModule_ContributePreCheckInLoadingFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PreCheckInErrorFragmentSubcomponent.Factory factory);
}
