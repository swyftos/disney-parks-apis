package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeTicketSalesOrderConfirmationFragment {

    public interface TicketSalesOrderConfirmationFragmentSubcomponent extends b<TicketSalesOrderConfirmationFragment> {

        public interface Factory extends b.a<TicketSalesOrderConfirmationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeTicketSalesOrderConfirmationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesOrderConfirmationFragmentSubcomponent.Factory factory);
}
