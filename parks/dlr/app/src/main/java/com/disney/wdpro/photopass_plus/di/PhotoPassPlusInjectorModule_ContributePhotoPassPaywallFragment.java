package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PhotoPassPlusInjectorModule_ContributePhotoPassPaywallFragment {

    public interface PhotoPassPaywallFragmentSubcomponent extends b<PhotoPassPaywallFragment> {

        public interface Factory extends b.a<PhotoPassPaywallFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassPlusInjectorModule_ContributePhotoPassPaywallFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PhotoPassPaywallFragmentSubcomponent.Factory factory);
}
