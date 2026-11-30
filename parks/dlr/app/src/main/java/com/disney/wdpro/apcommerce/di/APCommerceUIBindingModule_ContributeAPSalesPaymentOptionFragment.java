package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APSalesPaymentOptionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPSalesPaymentOptionFragment {

    public interface APSalesPaymentOptionFragmentSubcomponent extends b<APSalesPaymentOptionFragment> {

        public interface Factory extends b.a<APSalesPaymentOptionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPSalesPaymentOptionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APSalesPaymentOptionFragmentSubcomponent.Factory factory);
}
