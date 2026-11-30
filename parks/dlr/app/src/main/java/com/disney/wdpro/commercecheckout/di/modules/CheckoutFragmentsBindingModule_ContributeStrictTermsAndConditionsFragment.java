package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.modules.StrictTermsAndConditionsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeStrictTermsAndConditionsFragment {

    public interface StrictTermsAndConditionsFragmentSubcomponent extends b<StrictTermsAndConditionsFragment> {

        public interface Factory extends b.a<StrictTermsAndConditionsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeStrictTermsAndConditionsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(StrictTermsAndConditionsFragmentSubcomponent.Factory factory);
}
