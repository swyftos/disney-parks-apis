package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.ApDemographicInfoFragmentExt;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeApDemographicInfoFragmentExt {

    public interface ApDemographicInfoFragmentExtSubcomponent extends b<ApDemographicInfoFragmentExt> {

        public interface Factory extends b.a<ApDemographicInfoFragmentExt> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeApDemographicInfoFragmentExt() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ApDemographicInfoFragmentExtSubcomponent.Factory factory);
}
