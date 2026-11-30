package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APSalesDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPSalesDownFragment {

    public interface APSalesDownFragmentSubcomponent extends b<APSalesDownFragment> {

        public interface Factory extends b.a<APSalesDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPSalesDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APSalesDownFragmentSubcomponent.Factory factory);
}
