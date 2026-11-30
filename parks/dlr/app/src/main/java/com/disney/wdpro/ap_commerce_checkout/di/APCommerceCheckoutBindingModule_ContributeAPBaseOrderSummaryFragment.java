package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeAPBaseOrderSummaryFragment {

    public interface APBaseOrderSummaryFragmentSubcomponent extends b<APBaseOrderSummaryFragment> {

        public interface Factory extends b.a<APBaseOrderSummaryFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeAPBaseOrderSummaryFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APBaseOrderSummaryFragmentSubcomponent.Factory factory);
}
