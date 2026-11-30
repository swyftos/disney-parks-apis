package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeARPlusLensFragment {

    public interface ARPlusLensFragmentSubcomponent extends dagger.android.b<ARPlusLensFragment> {

        public interface Factory extends dagger.android.b.a<ARPlusLensFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeARPlusLensFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ARPlusLensFragmentSubcomponent.Factory factory);
}
