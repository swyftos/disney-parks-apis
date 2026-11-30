package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ui.linker.PhotoPassQRCodeFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassQRCodeFragment {

    public interface PhotoPassQRCodeFragmentSubcomponent extends dagger.android.b<PhotoPassQRCodeFragment> {

        public interface Factory extends dagger.android.b.a<PhotoPassQRCodeFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassQRCodeFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassQRCodeFragmentSubcomponent.Factory factory);
}
