package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.SelectPassWithAffiliationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeSelectPassWithAffiliationFragment {

    public interface SelectPassWithAffiliationFragmentSubcomponent extends b<SelectPassWithAffiliationFragment> {

        public interface Factory extends b.a<SelectPassWithAffiliationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeSelectPassWithAffiliationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SelectPassWithAffiliationFragmentSubcomponent.Factory factory);
}
