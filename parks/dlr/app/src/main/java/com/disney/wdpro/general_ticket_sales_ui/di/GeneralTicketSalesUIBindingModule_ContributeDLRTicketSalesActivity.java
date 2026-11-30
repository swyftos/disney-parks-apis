package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.activities.DLRTicketSalesActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeDLRTicketSalesActivity {

    public interface DLRTicketSalesActivitySubcomponent extends b<DLRTicketSalesActivity> {

        public interface Factory extends b.a<DLRTicketSalesActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeDLRTicketSalesActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DLRTicketSalesActivitySubcomponent.Factory factory);
}
