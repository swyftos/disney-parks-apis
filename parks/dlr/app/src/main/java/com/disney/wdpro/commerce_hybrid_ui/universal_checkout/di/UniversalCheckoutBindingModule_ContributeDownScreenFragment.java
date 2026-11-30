package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutDownScreenFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class UniversalCheckoutBindingModule_ContributeDownScreenFragment {

    public interface UniversalCheckoutDownScreenFragmentSubcomponent extends b<UniversalCheckoutDownScreenFragment> {

        public interface Factory extends b.a<UniversalCheckoutDownScreenFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private UniversalCheckoutBindingModule_ContributeDownScreenFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(UniversalCheckoutDownScreenFragmentSubcomponent.Factory factory);
}
