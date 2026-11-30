package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityDLR;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PhotoPassPlusInjectorModule_ContributePhotoPassPlusActivityDLR {

    public interface PhotoPassPlusActivityDLRSubcomponent extends b<PhotoPassPlusActivityDLR> {

        public interface Factory extends b.a<PhotoPassPlusActivityDLR> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassPlusInjectorModule_ContributePhotoPassPlusActivityDLR() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PhotoPassPlusActivityDLRSubcomponent.Factory factory);
}
