package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.photopass_plus.fragments.PhotoPassTermsAndConditionsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PhotoPassPlusInjectorModule_ContributePhotoPassTermsAndConditionsFragment {

    public interface PhotoPassTermsAndConditionsFragmentSubcomponent extends b<PhotoPassTermsAndConditionsFragment> {

        public interface Factory extends b.a<PhotoPassTermsAndConditionsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassPlusInjectorModule_ContributePhotoPassTermsAndConditionsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PhotoPassTermsAndConditionsFragmentSubcomponent.Factory factory);
}
