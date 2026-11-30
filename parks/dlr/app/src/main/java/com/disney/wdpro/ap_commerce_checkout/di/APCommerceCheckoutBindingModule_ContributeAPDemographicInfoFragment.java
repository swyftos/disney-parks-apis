package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeAPDemographicInfoFragment {

    public interface APDemographicInfoFragmentSubcomponent extends b<APDemographicInfoFragment> {

        public interface Factory extends b.a<APDemographicInfoFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeAPDemographicInfoFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APDemographicInfoFragmentSubcomponent.Factory factory);
}
