package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.fragment.DLRTicketSalesOrderConfirmationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeDLRTicketSalesOrderConfirmationFragment {

    public interface DLRTicketSalesOrderConfirmationFragmentSubcomponent extends b<DLRTicketSalesOrderConfirmationFragment> {

        public interface Factory extends b.a<DLRTicketSalesOrderConfirmationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeDLRTicketSalesOrderConfirmationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DLRTicketSalesOrderConfirmationFragmentSubcomponent.Factory factory);
}
