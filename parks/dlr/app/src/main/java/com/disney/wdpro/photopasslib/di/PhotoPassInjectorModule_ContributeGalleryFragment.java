package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeGalleryFragment {

    public interface GalleryFragmentSubcomponent extends dagger.android.b<GalleryFragment> {

        public interface Factory extends dagger.android.b.a<GalleryFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeGalleryFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(GalleryFragmentSubcomponent.Factory factory);
}
