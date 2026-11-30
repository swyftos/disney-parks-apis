package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.activities.CheckoutActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutActivityBindingModule_ContributeCheckoutActivity {

    public interface CheckoutActivitySubcomponent extends b<CheckoutActivity> {

        public interface Factory extends b.a<CheckoutActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutActivityBindingModule_ContributeCheckoutActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CheckoutActivitySubcomponent.Factory factory);
}
