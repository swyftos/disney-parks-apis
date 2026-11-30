package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeBaseOrderSummaryFragment {

    public interface BaseOrderSummaryFragmentSubcomponent extends b<BaseOrderSummaryFragment> {

        public interface Factory extends b.a<BaseOrderSummaryFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeBaseOrderSummaryFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseOrderSummaryFragmentSubcomponent.Factory factory);
}
