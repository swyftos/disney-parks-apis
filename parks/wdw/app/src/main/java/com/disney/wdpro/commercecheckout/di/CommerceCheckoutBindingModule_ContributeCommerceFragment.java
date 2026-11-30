package com.disney.wdpro.commercecheckout.di;

import com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes35.dex */
public abstract class CommerceCheckoutBindingModule_ContributeCommerceFragment {

    public interface CommerceFragmentSubcomponent extends b<CommerceFragment> {

        public interface Factory extends b.a<CommerceFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceCheckoutBindingModule_ContributeCommerceFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CommerceFragmentSubcomponent.Factory factory);
}
