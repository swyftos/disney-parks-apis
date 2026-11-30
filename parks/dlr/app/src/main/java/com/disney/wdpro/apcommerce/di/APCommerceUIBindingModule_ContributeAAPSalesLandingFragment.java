package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APSalesLandingFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAAPSalesLandingFragment {

    public interface APSalesLandingFragmentSubcomponent extends b<APSalesLandingFragment> {

        public interface Factory extends b.a<APSalesLandingFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAAPSalesLandingFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APSalesLandingFragmentSubcomponent.Factory factory);
}
