package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PhotoPassPlusInjectorModule_ContributePhotoPassPlusActivityWDW {

    public interface PhotoPassPlusActivityWDWSubcomponent extends b<PhotoPassPlusActivityWDW> {

        public interface Factory extends b.a<PhotoPassPlusActivityWDW> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassPlusInjectorModule_ContributePhotoPassPlusActivityWDW() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PhotoPassPlusActivityWDWSubcomponent.Factory factory);
}
