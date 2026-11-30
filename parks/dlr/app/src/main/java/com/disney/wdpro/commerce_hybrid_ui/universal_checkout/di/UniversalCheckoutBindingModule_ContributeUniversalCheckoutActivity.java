package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class UniversalCheckoutBindingModule_ContributeUniversalCheckoutActivity {

    public interface UniversalCheckoutActivitySubcomponent extends b<UniversalCheckoutActivity> {

        public interface Factory extends b.a<UniversalCheckoutActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private UniversalCheckoutBindingModule_ContributeUniversalCheckoutActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(UniversalCheckoutActivitySubcomponent.Factory factory);
}
