package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class VirtualQueueStackActivityModule_ContributeReviewDetailsFragment {

    public interface ReviewDetailsFragmentSubcomponent extends b<ReviewDetailsFragment> {

        public interface Factory extends b.a<ReviewDetailsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeReviewDetailsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReviewDetailsFragmentSubcomponent.Factory factory);
}
