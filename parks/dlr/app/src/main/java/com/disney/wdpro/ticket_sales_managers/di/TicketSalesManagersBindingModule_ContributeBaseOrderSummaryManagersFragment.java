package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.ticket_sales_managers.fragments.BaseOrderSummaryManagersFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketSalesManagersBindingModule_ContributeBaseOrderSummaryManagersFragment {

    public interface BaseOrderSummaryManagersFragmentSubcomponent extends b<BaseOrderSummaryManagersFragment> {

        public interface Factory extends b.a<BaseOrderSummaryManagersFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesManagersBindingModule_ContributeBaseOrderSummaryManagersFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseOrderSummaryManagersFragmentSubcomponent.Factory factory);
}
