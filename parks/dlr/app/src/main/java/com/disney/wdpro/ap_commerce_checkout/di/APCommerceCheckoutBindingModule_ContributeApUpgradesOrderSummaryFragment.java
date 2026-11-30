package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.ApUpgradesOrderSummaryFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeApUpgradesOrderSummaryFragment {

    public interface ApUpgradesOrderSummaryFragmentSubcomponent extends b<ApUpgradesOrderSummaryFragment> {

        public interface Factory extends b.a<ApUpgradesOrderSummaryFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeApUpgradesOrderSummaryFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ApUpgradesOrderSummaryFragmentSubcomponent.Factory factory);
}
