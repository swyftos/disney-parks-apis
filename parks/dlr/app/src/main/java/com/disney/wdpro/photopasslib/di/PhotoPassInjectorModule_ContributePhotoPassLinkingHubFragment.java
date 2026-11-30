package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassLinkingHubFragment {

    public interface PhotoPassLinkingHubFragmentSubcomponent extends dagger.android.b<PhotoPassLinkingHubFragment> {

        public interface Factory extends dagger.android.b.a<PhotoPassLinkingHubFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassLinkingHubFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassLinkingHubFragmentSubcomponent.Factory factory);
}
