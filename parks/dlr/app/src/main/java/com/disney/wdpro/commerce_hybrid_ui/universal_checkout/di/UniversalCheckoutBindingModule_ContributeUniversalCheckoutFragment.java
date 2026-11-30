package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class UniversalCheckoutBindingModule_ContributeUniversalCheckoutFragment {

    public interface UniversalCheckoutFragmentSubcomponent extends b<UniversalCheckoutFragment> {

        public interface Factory extends b.a<UniversalCheckoutFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private UniversalCheckoutBindingModule_ContributeUniversalCheckoutFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(UniversalCheckoutFragmentSubcomponent.Factory factory);
}
