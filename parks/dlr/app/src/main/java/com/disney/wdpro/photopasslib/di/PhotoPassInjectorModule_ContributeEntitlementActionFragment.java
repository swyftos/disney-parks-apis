package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeEntitlementActionFragment {

    public interface EntitlementActivationFragmentSubcomponent extends dagger.android.b<EntitlementActivationFragment> {

        public interface Factory extends dagger.android.b.a<EntitlementActivationFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeEntitlementActionFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(EntitlementActivationFragmentSubcomponent.Factory factory);
}
