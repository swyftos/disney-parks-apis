package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddEditCreditCompactFragment {

    public interface AddEditCreditCompactFragmentSubcomponent extends b<AddEditCreditCompactFragment> {

        public interface Factory extends b.a<AddEditCreditCompactFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddEditCreditCompactFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddEditCreditCompactFragmentSubcomponent.Factory factory);
}
