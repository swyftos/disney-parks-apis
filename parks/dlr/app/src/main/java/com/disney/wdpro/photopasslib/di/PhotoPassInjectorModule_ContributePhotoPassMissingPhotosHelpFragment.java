package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassMissingPhotosHelpFragment {

    public interface PhotoPassMissingPhotosHelpFragmentSubcomponent extends dagger.android.b<PhotoPassMissingPhotosHelpFragment> {

        public interface Factory extends dagger.android.b.a<PhotoPassMissingPhotosHelpFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassMissingPhotosHelpFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassMissingPhotosHelpFragmentSubcomponent.Factory factory);
}
