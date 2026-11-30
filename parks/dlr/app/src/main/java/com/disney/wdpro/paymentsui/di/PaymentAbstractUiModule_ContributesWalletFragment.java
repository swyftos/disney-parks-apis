package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.WalletFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesWalletFragment {

    public interface WalletFragmentSubcomponent extends b<WalletFragment> {

        public interface Factory extends b.a<WalletFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesWalletFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WalletFragmentSubcomponent.Factory factory);
}
