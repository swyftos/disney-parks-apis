package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPCommerceBaseFragment {

    public interface APCommerceBaseFragmentSubcomponent extends b<APCommerceBaseFragment> {

        public interface Factory extends b.a<APCommerceBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPCommerceBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APCommerceBaseFragmentSubcomponent.Factory factory);
}
