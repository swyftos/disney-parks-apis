package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesPaymentFragment {

    public interface PaymentFragmentSubcomponent extends b<PaymentFragment> {

        public interface Factory extends b.a<PaymentFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesPaymentFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PaymentFragmentSubcomponent.Factory factory);
}
