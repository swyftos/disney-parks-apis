package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.ApUpgradeGuestSelectionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeApUpgradeGuestSelectionFragment {

    public interface ApUpgradeGuestSelectionFragmentSubcomponent extends b<ApUpgradeGuestSelectionFragment> {

        public interface Factory extends b.a<ApUpgradeGuestSelectionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeApUpgradeGuestSelectionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ApUpgradeGuestSelectionFragmentSubcomponent.Factory factory);
}
