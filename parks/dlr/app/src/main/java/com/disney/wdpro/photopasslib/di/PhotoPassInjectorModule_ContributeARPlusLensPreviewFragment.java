package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeARPlusLensPreviewFragment {

    public interface ARPlusLensPreviewFragmentSubcomponent extends dagger.android.b<ARPlusLensPreviewFragment> {

        public interface Factory extends dagger.android.b.a<ARPlusLensPreviewFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeARPlusLensPreviewFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ARPlusLensPreviewFragmentSubcomponent.Factory factory);
}
