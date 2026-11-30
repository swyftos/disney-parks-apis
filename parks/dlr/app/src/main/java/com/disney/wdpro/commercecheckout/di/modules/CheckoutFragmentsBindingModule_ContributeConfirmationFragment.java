package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeConfirmationFragment {

    public interface ConfirmationFragmentSubcomponent extends b<ConfirmationFragment> {

        public interface Factory extends b.a<ConfirmationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeConfirmationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ConfirmationFragmentSubcomponent.Factory factory);
}
