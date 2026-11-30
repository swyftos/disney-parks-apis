package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.ApRenewalAddOnSelectionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeApRenewalAddOnSelectionFragment {

    public interface ApRenewalAddOnSelectionFragmentSubcomponent extends b<ApRenewalAddOnSelectionFragment> {

        public interface Factory extends b.a<ApRenewalAddOnSelectionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeApRenewalAddOnSelectionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ApRenewalAddOnSelectionFragmentSubcomponent.Factory factory);
}
