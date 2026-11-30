package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeGalleryActivity {

    public interface GalleryActivitySubcomponent extends dagger.android.b<GalleryActivity> {

        public interface Factory extends dagger.android.b.a<GalleryActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeGalleryActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(GalleryActivitySubcomponent.Factory factory);
}
