package com.disney.wdpro.dinecheckin.confirmation.di;

import com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class CheckInConfirmationFragmentBindingModule_ContributeCheckInConfirmationFragment {

    public interface CheckInConfirmationFragmentSubcomponent extends b<CheckInConfirmationFragment> {

        public interface Factory extends b.a<CheckInConfirmationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckInConfirmationFragmentBindingModule_ContributeCheckInConfirmationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CheckInConfirmationFragmentSubcomponent.Factory factory);
}
