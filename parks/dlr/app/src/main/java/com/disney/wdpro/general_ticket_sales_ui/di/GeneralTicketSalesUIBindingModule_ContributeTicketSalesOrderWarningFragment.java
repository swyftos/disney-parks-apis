package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderWarningFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeTicketSalesOrderWarningFragment {

    public interface TicketSalesOrderWarningFragmentSubcomponent extends b<TicketSalesOrderWarningFragment> {

        public interface Factory extends b.a<TicketSalesOrderWarningFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeTicketSalesOrderWarningFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesOrderWarningFragmentSubcomponent.Factory factory);
}
