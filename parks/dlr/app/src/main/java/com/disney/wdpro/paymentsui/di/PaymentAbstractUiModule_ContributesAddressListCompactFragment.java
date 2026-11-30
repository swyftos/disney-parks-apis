package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddressListCompactFragment {

    public interface AddressListCompactFragmentSubcomponent extends b<AddressListCompactFragment> {

        public interface Factory extends b.a<AddressListCompactFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddressListCompactFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddressListCompactFragmentSubcomponent.Factory factory);
}
