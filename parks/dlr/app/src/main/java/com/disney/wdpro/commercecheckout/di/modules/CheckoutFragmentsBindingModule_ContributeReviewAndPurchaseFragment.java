package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeReviewAndPurchaseFragment {

    public interface ReviewAndPurchaseFragmentSubcomponent extends b<ReviewAndPurchaseFragment> {

        public interface Factory extends b.a<ReviewAndPurchaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeReviewAndPurchaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReviewAndPurchaseFragmentSubcomponent.Factory factory);
}
