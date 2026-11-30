package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.ApSalesAddOnSelectionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeApSalesAddOnSelectionFragment {

    public interface ApSalesAddOnSelectionFragmentSubcomponent extends b<ApSalesAddOnSelectionFragment> {

        public interface Factory extends b.a<ApSalesAddOnSelectionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeApSalesAddOnSelectionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ApSalesAddOnSelectionFragmentSubcomponent.Factory factory);
}
