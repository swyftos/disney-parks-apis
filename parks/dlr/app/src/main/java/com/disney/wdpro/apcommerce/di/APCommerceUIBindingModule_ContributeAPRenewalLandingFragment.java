package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APRenewalLandingFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPRenewalLandingFragment {

    public interface APRenewalLandingFragmentSubcomponent extends b<APRenewalLandingFragment> {

        public interface Factory extends b.a<APRenewalLandingFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPRenewalLandingFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APRenewalLandingFragmentSubcomponent.Factory factory);
}
