package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesOrderSummaryFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeGeneralTicketSalesOrderSummaryFragment {

    public interface GeneralTicketSalesOrderSummaryFragmentSubcomponent extends b<GeneralTicketSalesOrderSummaryFragment> {

        public interface Factory extends b.a<GeneralTicketSalesOrderSummaryFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeGeneralTicketSalesOrderSummaryFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(GeneralTicketSalesOrderSummaryFragmentSubcomponent.Factory factory);
}
