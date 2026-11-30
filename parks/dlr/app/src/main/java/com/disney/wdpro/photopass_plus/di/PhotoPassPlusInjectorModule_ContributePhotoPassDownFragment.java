package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.photopass_plus.fragments.PhotoPassDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PhotoPassPlusInjectorModule_ContributePhotoPassDownFragment {

    public interface PhotoPassDownFragmentSubcomponent extends b<PhotoPassDownFragment> {

        public interface Factory extends b.a<PhotoPassDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassPlusInjectorModule_ContributePhotoPassDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PhotoPassDownFragmentSubcomponent.Factory factory);
}
