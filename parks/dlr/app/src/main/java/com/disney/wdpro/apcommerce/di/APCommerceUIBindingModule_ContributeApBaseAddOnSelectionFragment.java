package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeApBaseAddOnSelectionFragment {

    public interface ApBaseAddOnSelectionFragmentSubcomponent extends b<ApBaseAddOnSelectionFragment> {

        public interface Factory extends b.a<ApBaseAddOnSelectionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeApBaseAddOnSelectionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ApBaseAddOnSelectionFragmentSubcomponent.Factory factory);
}
