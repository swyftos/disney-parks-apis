package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeAPOrderConfirmationFragment {

    public interface APOrderConfirmationFragmentSubcomponent extends b<APOrderConfirmationFragment> {

        public interface Factory extends b.a<APOrderConfirmationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeAPOrderConfirmationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APOrderConfirmationFragmentSubcomponent.Factory factory);
}
