package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderConfirmationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PhotoPassPlusInjectorModule_ContributePhotoPassOrderConfirmationFragment {

    public interface PhotoPassOrderConfirmationFragmentSubcomponent extends b<PhotoPassOrderConfirmationFragment> {

        public interface Factory extends b.a<PhotoPassOrderConfirmationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassPlusInjectorModule_ContributePhotoPassOrderConfirmationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PhotoPassOrderConfirmationFragmentSubcomponent.Factory factory);
}
