package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeChangePassFragment {

    public interface ChangePassFragmentSubcomponent extends b<ChangePassFragment> {

        public interface Factory extends b.a<ChangePassFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeChangePassFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ChangePassFragmentSubcomponent.Factory factory);
}
