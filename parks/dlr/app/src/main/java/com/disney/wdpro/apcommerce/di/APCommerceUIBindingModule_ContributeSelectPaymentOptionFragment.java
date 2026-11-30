package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.SelectPaymentOptionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeSelectPaymentOptionFragment {

    public interface SelectPaymentOptionFragmentSubcomponent extends b<SelectPaymentOptionFragment> {

        public interface Factory extends b.a<SelectPaymentOptionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeSelectPaymentOptionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SelectPaymentOptionFragmentSubcomponent.Factory factory);
}
