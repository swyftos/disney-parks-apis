package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassDetailViewActivity {

    public interface PhotoPassDetailViewActivitySubcomponent extends dagger.android.b<PhotoPassDetailViewActivity> {

        public interface Factory extends dagger.android.b.a<PhotoPassDetailViewActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassDetailViewActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassDetailViewActivitySubcomponent.Factory factory);
}
