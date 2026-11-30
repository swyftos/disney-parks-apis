package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.activities.WalletMergeActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesWalletMergeActivity {

    public interface WalletMergeActivitySubcomponent extends b<WalletMergeActivity> {

        public interface Factory extends b.a<WalletMergeActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesWalletMergeActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WalletMergeActivitySubcomponent.Factory factory);
}
