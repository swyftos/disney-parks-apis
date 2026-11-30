package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.activation.ui.EntitlementSingleActivationFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeEntitlementSingleActivationFragment {

    public interface EntitlementSingleActivationFragmentSubcomponent extends dagger.android.b<EntitlementSingleActivationFragment> {

        public interface Factory extends dagger.android.b.a<EntitlementSingleActivationFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeEntitlementSingleActivationFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(EntitlementSingleActivationFragmentSubcomponent.Factory factory);
}
