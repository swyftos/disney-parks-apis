package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.fragment.WDWTicketSalesOrderConfirmationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeWDWTicketSalesOrderConfirmationFragment {

    public interface WDWTicketSalesOrderConfirmationFragmentSubcomponent extends b<WDWTicketSalesOrderConfirmationFragment> {

        public interface Factory extends b.a<WDWTicketSalesOrderConfirmationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeWDWTicketSalesOrderConfirmationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WDWTicketSalesOrderConfirmationFragmentSubcomponent.Factory factory);
}
