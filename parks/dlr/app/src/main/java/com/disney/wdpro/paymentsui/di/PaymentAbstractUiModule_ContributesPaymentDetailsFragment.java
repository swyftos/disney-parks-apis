package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesPaymentDetailsFragment {

    public interface PaymentDetailsFragmentSubcomponent extends b<PaymentDetailsFragment> {

        public interface Factory extends b.a<PaymentDetailsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesPaymentDetailsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PaymentDetailsFragmentSubcomponent.Factory factory);
}
