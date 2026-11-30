package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.di;

import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesDownScreenFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class TicketSalesHybridBindingModule_ContributeDownScreenFragment {

    public interface TicketSalesDownScreenFragmentSubcomponent extends b<TicketSalesDownScreenFragment> {

        public interface Factory extends b.a<TicketSalesDownScreenFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesHybridBindingModule_ContributeDownScreenFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesDownScreenFragmentSubcomponent.Factory factory);
}
