package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesCheckoutFragment {

    public interface CheckoutFragmentSubcomponent extends b<CheckoutFragment> {

        public interface Factory extends b.a<CheckoutFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesCheckoutFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CheckoutFragmentSubcomponent.Factory factory);
}
