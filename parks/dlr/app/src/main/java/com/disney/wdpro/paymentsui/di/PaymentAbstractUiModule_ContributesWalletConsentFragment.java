package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.WalletConsentFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesWalletConsentFragment {

    public interface WalletConsentFragmentSubcomponent extends b<WalletConsentFragment> {

        public interface Factory extends b.a<WalletConsentFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesWalletConsentFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WalletConsentFragmentSubcomponent.Factory factory);
}
