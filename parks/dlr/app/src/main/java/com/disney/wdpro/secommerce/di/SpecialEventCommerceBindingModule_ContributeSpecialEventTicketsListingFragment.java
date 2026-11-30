package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.secommerce.ui.fragments.SpecialEventTicketsListingFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class SpecialEventCommerceBindingModule_ContributeSpecialEventTicketsListingFragment {

    public interface SpecialEventTicketsListingFragmentSubcomponent extends b<SpecialEventTicketsListingFragment> {

        public interface Factory extends b.a<SpecialEventTicketsListingFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private SpecialEventCommerceBindingModule_ContributeSpecialEventTicketsListingFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SpecialEventTicketsListingFragmentSubcomponent.Factory factory);
}
