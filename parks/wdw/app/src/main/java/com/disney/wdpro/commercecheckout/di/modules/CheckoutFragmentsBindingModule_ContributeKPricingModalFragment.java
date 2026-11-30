package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.KPricingModalFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes35.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeKPricingModalFragment {

    public interface KPricingModalFragmentSubcomponent extends b<KPricingModalFragment> {

        public interface Factory extends b.a<KPricingModalFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeKPricingModalFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(KPricingModalFragmentSubcomponent.Factory factory);
}
