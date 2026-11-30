package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APSalesGuestSelectionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPSalesGuestSelectionFragment {

    public interface APSalesGuestSelectionFragmentSubcomponent extends b<APSalesGuestSelectionFragment> {

        public interface Factory extends b.a<APSalesGuestSelectionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPSalesGuestSelectionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APSalesGuestSelectionFragmentSubcomponent.Factory factory);
}
