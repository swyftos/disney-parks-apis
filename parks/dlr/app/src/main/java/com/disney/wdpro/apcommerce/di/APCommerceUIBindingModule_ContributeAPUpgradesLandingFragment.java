package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPUpgradesLandingFragment {

    public interface APUpgradesLandingFragmentSubcomponent extends b<APUpgradesLandingFragment> {

        public interface Factory extends b.a<APUpgradesLandingFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPUpgradesLandingFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APUpgradesLandingFragmentSubcomponent.Factory factory);
}
