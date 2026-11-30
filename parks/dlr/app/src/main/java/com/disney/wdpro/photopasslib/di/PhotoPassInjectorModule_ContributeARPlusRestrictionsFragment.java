package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusRestrictionsFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeARPlusRestrictionsFragment {

    public interface ARPlusRestrictionsFragmentSubcomponent extends dagger.android.b<ARPlusRestrictionsFragment> {

        public interface Factory extends dagger.android.b.a<ARPlusRestrictionsFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeARPlusRestrictionsFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ARPlusRestrictionsFragmentSubcomponent.Factory factory);
}
