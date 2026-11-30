package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.di;

import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class TicketSalesHybridBindingModule_ContributeTicketSalesHybridFragment {

    public interface TicketSalesHybridFragmentSubcomponent extends b<TicketSalesHybridFragment> {

        public interface Factory extends b.a<TicketSalesHybridFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesHybridBindingModule_ContributeTicketSalesHybridFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesHybridFragmentSubcomponent.Factory factory);
}
