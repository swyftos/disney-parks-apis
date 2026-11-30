package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APSalesReviewImportantDetailsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPSalesReviewImportantDetailsFragment {

    public interface APSalesReviewImportantDetailsFragmentSubcomponent extends b<APSalesReviewImportantDetailsFragment> {

        public interface Factory extends b.a<APSalesReviewImportantDetailsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPSalesReviewImportantDetailsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APSalesReviewImportantDetailsFragmentSubcomponent.Factory factory);
}
