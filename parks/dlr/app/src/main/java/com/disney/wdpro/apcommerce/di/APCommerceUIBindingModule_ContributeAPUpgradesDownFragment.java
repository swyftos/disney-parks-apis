package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.APUpgradesDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPUpgradesDownFragment {

    public interface APUpgradesDownFragmentSubcomponent extends b<APUpgradesDownFragment> {

        public interface Factory extends b.a<APUpgradesDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPUpgradesDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APUpgradesDownFragmentSubcomponent.Factory factory);
}
