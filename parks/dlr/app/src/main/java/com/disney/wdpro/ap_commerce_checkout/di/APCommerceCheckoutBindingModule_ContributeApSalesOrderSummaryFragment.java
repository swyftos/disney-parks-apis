package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.ap_sales.ApSalesOrderSummaryFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeApSalesOrderSummaryFragment {

    public interface ApSalesOrderSummaryFragmentSubcomponent extends b<ApSalesOrderSummaryFragment> {

        public interface Factory extends b.a<ApSalesOrderSummaryFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeApSalesOrderSummaryFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ApSalesOrderSummaryFragmentSubcomponent.Factory factory);
}
