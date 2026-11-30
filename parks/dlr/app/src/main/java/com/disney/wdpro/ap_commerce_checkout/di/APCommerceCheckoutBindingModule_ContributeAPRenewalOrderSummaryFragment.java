package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.APRenewalOrderSummaryFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeAPRenewalOrderSummaryFragment {

    public interface APRenewalOrderSummaryFragmentSubcomponent extends b<APRenewalOrderSummaryFragment> {

        public interface Factory extends b.a<APRenewalOrderSummaryFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeAPRenewalOrderSummaryFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APRenewalOrderSummaryFragmentSubcomponent.Factory factory);
}
