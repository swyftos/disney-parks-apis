package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesPaymentOptionsFragment {

    public interface PaymentOptionsFragmentSubcomponent extends b<PaymentOptionsFragment> {

        public interface Factory extends b.a<PaymentOptionsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesPaymentOptionsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PaymentOptionsFragmentSubcomponent.Factory factory);
}
