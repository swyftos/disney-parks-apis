package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.activation.ui.MultipleEntitlementActivationFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeEntitlementActivationFragment {

    public interface MultipleEntitlementActivationFragmentSubcomponent extends dagger.android.b<MultipleEntitlementActivationFragment> {

        public interface Factory extends dagger.android.b.a<MultipleEntitlementActivationFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeEntitlementActivationFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MultipleEntitlementActivationFragmentSubcomponent.Factory factory);
}
