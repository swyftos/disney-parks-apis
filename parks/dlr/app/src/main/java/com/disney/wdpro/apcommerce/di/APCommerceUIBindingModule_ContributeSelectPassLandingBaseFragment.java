package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeSelectPassLandingBaseFragment {

    public interface SelectPassLandingBaseFragmentSubcomponent extends b<SelectPassLandingBaseFragment> {

        public interface Factory extends b.a<SelectPassLandingBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeSelectPassLandingBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SelectPassLandingBaseFragmentSubcomponent.Factory factory);
}
