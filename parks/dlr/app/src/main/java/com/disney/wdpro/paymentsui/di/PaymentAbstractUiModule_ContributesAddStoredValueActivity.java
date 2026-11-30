package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.activities.AddStoredValueActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddStoredValueActivity {

    public interface AddStoredValueActivitySubcomponent extends b<AddStoredValueActivity> {

        public interface Factory extends b.a<AddStoredValueActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddStoredValueActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddStoredValueActivitySubcomponent.Factory factory);
}
