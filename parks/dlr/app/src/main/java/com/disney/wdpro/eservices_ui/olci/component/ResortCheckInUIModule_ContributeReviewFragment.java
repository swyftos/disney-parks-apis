package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.ReviewFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeReviewFragment {

    public interface ReviewFragmentSubcomponent extends dagger.android.b<ReviewFragment> {

        public interface Factory extends dagger.android.b.a<ReviewFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeReviewFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ReviewFragmentSubcomponent.Factory factory);
}
