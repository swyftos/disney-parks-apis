package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.base.BaseResidencyValidationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeBaseResidencyValidationFragment {

    public interface BaseResidencyValidationFragmentSubcomponent extends b<BaseResidencyValidationFragment> {

        public interface Factory extends b.a<BaseResidencyValidationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeBaseResidencyValidationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseResidencyValidationFragmentSubcomponent.Factory factory);
}
