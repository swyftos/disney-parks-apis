package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddEditAddressCompactFragment {

    public interface AddEditAddressCompactFragmentSubcomponent extends b<AddEditAddressCompactFragment> {

        public interface Factory extends b.a<AddEditAddressCompactFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddEditAddressCompactFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddEditAddressCompactFragmentSubcomponent.Factory factory);
}
