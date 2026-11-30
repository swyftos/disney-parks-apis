package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddEditCreditCardFragment {

    public interface AddEditCreditCardFragmentSubcomponent extends b<AddEditCreditCardFragment> {

        public interface Factory extends b.a<AddEditCreditCardFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddEditCreditCardFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddEditCreditCardFragmentSubcomponent.Factory factory);
}
