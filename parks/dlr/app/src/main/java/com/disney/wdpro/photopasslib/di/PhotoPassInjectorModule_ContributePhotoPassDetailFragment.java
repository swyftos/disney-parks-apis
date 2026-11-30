package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassDetailFragment {

    public interface PhotoPassDetailFragmentSubcomponent extends dagger.android.b<PhotoPassDetailFragment> {

        public interface Factory extends dagger.android.b.a<PhotoPassDetailFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassDetailFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassDetailFragmentSubcomponent.Factory factory);
}
