package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderSummaryFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PhotoPassPlusInjectorModule_ContributePhotoPassOrderSummaryFragment {

    public interface PhotoPassOrderSummaryFragmentSubcomponent extends b<PhotoPassOrderSummaryFragment> {

        public interface Factory extends b.a<PhotoPassOrderSummaryFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassPlusInjectorModule_ContributePhotoPassOrderSummaryFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PhotoPassOrderSummaryFragmentSubcomponent.Factory factory);
}
