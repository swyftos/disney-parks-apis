package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APRenewalsDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPRenewalsDownFragment {

    public interface APRenewalsDownFragmentSubcomponent extends b<APRenewalsDownFragment> {

        public interface Factory extends b.a<APRenewalsDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPRenewalsDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APRenewalsDownFragmentSubcomponent.Factory factory);
}
