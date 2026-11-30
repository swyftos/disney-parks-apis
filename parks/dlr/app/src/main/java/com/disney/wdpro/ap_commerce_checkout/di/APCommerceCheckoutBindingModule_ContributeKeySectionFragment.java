package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.KeySectionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeKeySectionFragment {

    public interface KeySectionFragmentSubcomponent extends b<KeySectionFragment> {

        public interface Factory extends b.a<KeySectionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeKeySectionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(KeySectionFragmentSubcomponent.Factory factory);
}
