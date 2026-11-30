package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesPaymentOneClickFragment {

    public interface PaymentOneClickFragmentSubcomponent extends b<PaymentOneClickFragment> {

        public interface Factory extends b.a<PaymentOneClickFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesPaymentOneClickFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PaymentOneClickFragmentSubcomponent.Factory factory);
}
