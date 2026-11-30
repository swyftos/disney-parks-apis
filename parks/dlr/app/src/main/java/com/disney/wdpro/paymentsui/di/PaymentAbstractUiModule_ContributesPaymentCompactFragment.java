package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesPaymentCompactFragment {

    public interface PaymentCompactFragmentSubcomponent extends b<PaymentCompactFragment> {

        public interface Factory extends b.a<PaymentCompactFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesPaymentCompactFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PaymentCompactFragmentSubcomponent.Factory factory);
}
