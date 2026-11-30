package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeARPlusExploreLensFragment {

    public interface ARPlusExploreLensFragmentSubcomponent extends dagger.android.b<ARPlusExploreLensFragment> {

        public interface Factory extends dagger.android.b.a<ARPlusExploreLensFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeARPlusExploreLensFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ARPlusExploreLensFragmentSubcomponent.Factory factory);
}
