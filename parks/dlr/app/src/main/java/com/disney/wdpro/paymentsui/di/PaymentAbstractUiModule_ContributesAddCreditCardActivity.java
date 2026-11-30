package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddCreditCardActivity {

    public interface AddCreditCardActivitySubcomponent extends b<AddCreditCardActivity> {

        public interface Factory extends b.a<AddCreditCardActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddCreditCardActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddCreditCardActivitySubcomponent.Factory factory);
}
