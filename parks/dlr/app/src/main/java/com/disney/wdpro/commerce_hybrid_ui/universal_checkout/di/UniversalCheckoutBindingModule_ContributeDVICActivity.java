package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.DVICActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class UniversalCheckoutBindingModule_ContributeDVICActivity {

    public interface DVICActivitySubcomponent extends b<DVICActivity> {

        public interface Factory extends b.a<DVICActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private UniversalCheckoutBindingModule_ContributeDVICActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DVICActivitySubcomponent.Factory factory);
}
