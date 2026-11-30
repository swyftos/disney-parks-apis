package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesPaymentCheckoutFragment {

    public interface PaymentCheckoutFragmentSubcomponent extends b<PaymentCheckoutFragment> {

        public interface Factory extends b.a<PaymentCheckoutFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesPaymentCheckoutFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PaymentCheckoutFragmentSubcomponent.Factory factory);
}
