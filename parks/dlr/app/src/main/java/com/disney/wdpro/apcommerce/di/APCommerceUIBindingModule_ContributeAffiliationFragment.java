package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.AffiliationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAffiliationFragment {

    public interface AffiliationFragmentSubcomponent extends b<AffiliationFragment> {

        public interface Factory extends b.a<AffiliationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAffiliationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AffiliationFragmentSubcomponent.Factory factory);
}
