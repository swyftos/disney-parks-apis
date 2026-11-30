package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeViewAndSignAgreementFragment {

    public interface ViewAndSignAgreementFragmentSubcomponent extends b<ViewAndSignAgreementFragment> {

        public interface Factory extends b.a<ViewAndSignAgreementFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeViewAndSignAgreementFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ViewAndSignAgreementFragmentSubcomponent.Factory factory);
}
