package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ui.linker.auto.PhotoPassIdScanFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassIdScanFragment {

    public interface PhotoPassIdScanFragmentSubcomponent extends dagger.android.b<PhotoPassIdScanFragment> {

        public interface Factory extends dagger.android.b.a<PhotoPassIdScanFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassIdScanFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassIdScanFragmentSubcomponent.Factory factory);
}
