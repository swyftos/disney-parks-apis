package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.ChaseActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class UniversalCheckoutBindingModule_ContributeChaseActivity {

    public interface ChaseActivitySubcomponent extends b<ChaseActivity> {

        public interface Factory extends b.a<ChaseActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private UniversalCheckoutBindingModule_ContributeChaseActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ChaseActivitySubcomponent.Factory factory);
}
