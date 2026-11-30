package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.secommerce.ui.fragments.SpecialEventCommerceBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class SpecialEventCommerceBindingModule_ContributeSpecialEventCommerceBaseFragment {

    public interface SpecialEventCommerceBaseFragmentSubcomponent extends b<SpecialEventCommerceBaseFragment> {

        public interface Factory extends b.a<SpecialEventCommerceBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private SpecialEventCommerceBindingModule_ContributeSpecialEventCommerceBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SpecialEventCommerceBaseFragmentSubcomponent.Factory factory);
}
