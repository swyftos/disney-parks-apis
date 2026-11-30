package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.activities.DpayOpenWalletActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesDpayOpenWalletActivity {

    public interface DpayOpenWalletActivitySubcomponent extends b<DpayOpenWalletActivity> {

        public interface Factory extends b.a<DpayOpenWalletActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesDpayOpenWalletActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DpayOpenWalletActivitySubcomponent.Factory factory);
}
