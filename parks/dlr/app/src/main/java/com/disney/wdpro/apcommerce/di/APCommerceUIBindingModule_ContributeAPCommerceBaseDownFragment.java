package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPCommerceBaseDownFragment {

    public interface APCommerceBaseDownFragmentSubcomponent extends b<APCommerceBaseDownFragment> {

        public interface Factory extends b.a<APCommerceBaseDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPCommerceBaseDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APCommerceBaseDownFragmentSubcomponent.Factory factory);
}
