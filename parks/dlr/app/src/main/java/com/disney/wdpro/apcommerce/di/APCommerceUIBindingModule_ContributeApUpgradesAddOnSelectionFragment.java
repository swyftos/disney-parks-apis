package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.ApUpgradesAddOnSelectionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeApUpgradesAddOnSelectionFragment {

    public interface ApUpgradesAddOnSelectionFragmentSubcomponent extends b<ApUpgradesAddOnSelectionFragment> {

        public interface Factory extends b.a<ApUpgradesAddOnSelectionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeApUpgradesAddOnSelectionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ApUpgradesAddOnSelectionFragmentSubcomponent.Factory factory);
}
