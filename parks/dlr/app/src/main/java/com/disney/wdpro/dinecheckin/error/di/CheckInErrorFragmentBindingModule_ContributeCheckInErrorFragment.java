package com.disney.wdpro.dinecheckin.error.di;

import com.disney.wdpro.dinecheckin.error.CheckInErrorFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class CheckInErrorFragmentBindingModule_ContributeCheckInErrorFragment {

    public interface CheckInErrorFragmentSubcomponent extends b<CheckInErrorFragment> {

        public interface Factory extends b.a<CheckInErrorFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckInErrorFragmentBindingModule_ContributeCheckInErrorFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CheckInErrorFragmentSubcomponent.Factory factory);
}
