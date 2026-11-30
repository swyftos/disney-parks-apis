package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeCommerceAPDemographicInfoFragment {

    public interface CommerceAPDemographicInfoFragmentSubcomponent extends b<CommerceAPDemographicInfoFragment> {

        public interface Factory extends b.a<CommerceAPDemographicInfoFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeCommerceAPDemographicInfoFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CommerceAPDemographicInfoFragmentSubcomponent.Factory factory);
}
