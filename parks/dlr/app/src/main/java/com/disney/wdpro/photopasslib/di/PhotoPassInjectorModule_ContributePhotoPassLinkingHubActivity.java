package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ui.activities.PhotoPassLinkingHubActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassLinkingHubActivity {

    public interface PhotoPassLinkingHubActivitySubcomponent extends dagger.android.b<PhotoPassLinkingHubActivity> {

        public interface Factory extends dagger.android.b.a<PhotoPassLinkingHubActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassLinkingHubActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassLinkingHubActivitySubcomponent.Factory factory);
}
