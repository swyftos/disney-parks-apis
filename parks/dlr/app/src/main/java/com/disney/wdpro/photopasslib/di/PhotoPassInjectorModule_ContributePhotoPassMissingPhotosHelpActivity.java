package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassMissingPhotosHelpActivity {

    public interface PhotoPassMissingPhotosHelpActivitySubcomponent extends dagger.android.b<PhotoPassMissingPhotosHelpActivity> {

        public interface Factory extends dagger.android.b.a<PhotoPassMissingPhotosHelpActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassMissingPhotosHelpActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassMissingPhotosHelpActivitySubcomponent.Factory factory);
}
